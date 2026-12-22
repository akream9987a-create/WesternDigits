package dev.akram.westerndigits;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class WesternDigitsClient implements ClientModInitializer {
    public static final String MOD_ID = "western_digits";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("WesternDigits loaded: localized digits will be normalized in outgoing commands.");
    }
}
