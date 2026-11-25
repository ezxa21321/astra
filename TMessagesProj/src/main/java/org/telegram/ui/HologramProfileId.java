package org.telegram.ui;

/** Formats Telegram peer identifiers for the selected API convention. */
final class HologramProfileId {
    private HologramProfileId() { }

    static long format(long userId, long chatId, boolean channel, int mode) {
        if (userId != 0) return userId;
        if (mode != 2) return chatId;
        return channel ? -1_000_000_000_000L - chatId : -chatId;
    }
}
