package base;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import utils.ConfigReader;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class AppiumServerManager {

    private static AppiumDriverLocalService service;
    private static boolean startedByTest;

    private AppiumServerManager() {
    }

    public static void startServer() {
        if (!Boolean.parseBoolean(ConfigReader.get("appium.server.auto.start"))) {
            return;
        }

        if (service != null && service.isRunning()) {
            return;
        }

        if (isServerRunning()) {
            startedByTest = false;
            return;
        }

        AppiumServiceBuilder builder = new AppiumServiceBuilder()
                .withIPAddress(getServerUri().getHost())
                .usingPort(getServerUri().getPort())
                .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
                .withArgument(GeneralServerFlag.LOG_LEVEL, ConfigReader.get("appium.server.log.level"));

        setExecutablePaths(builder);

        service = AppiumDriverLocalService.buildService(builder);
        service.start();
        startedByTest = true;
    }

    public static void stopServer() {
        if (startedByTest && service != null && service.isRunning()) {
            service.stop();
        }
        service = null;
        startedByTest = false;
    }

    private static URI getServerUri() {
        return URI.create(ConfigReader.get("appium.server.url"));
    }

    private static boolean isServerRunning() {
        try {
            URL statusUrl = getServerUri().resolve("/status").toURL();
            HttpURLConnection connection = (HttpURLConnection) statusUrl.openConnection();
            connection.setConnectTimeout(1000);
            connection.setReadTimeout(1000);
            connection.setRequestMethod("GET");
            return connection.getResponseCode() == HttpURLConnection.HTTP_OK;
        } catch (IOException | IllegalArgumentException e) {
            return false;
        }
    }

    private static void setExecutablePaths(AppiumServiceBuilder builder) {
        String nodePath = ConfigReader.get("appium.node.path");
        String appiumJsPath = ConfigReader.get("appium.js.path");

        if (nodePath != null && !nodePath.isBlank()) {
            builder.usingDriverExecutable(new File(nodePath));
        }

        if (appiumJsPath != null && !appiumJsPath.isBlank()) {
            builder.withAppiumJS(new File(appiumJsPath));
        }
    }
}
