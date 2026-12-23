package com.xkingdark.networkprotocolerror;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("Network Protocol Error");

    @Override
    public void onInitializeClient() {
        LOGGER.info("Version: {}", BuildInfo.VERSION);
        LOGGER.info("Branch: {}", BuildInfo.BRANCH);
        LOGGER.info("Commit hash: {}", BuildInfo.COMMIT_HASH);
        LOGGER.info("Build ID: {}", BuildInfo.BUILD_ID);
    }
}
