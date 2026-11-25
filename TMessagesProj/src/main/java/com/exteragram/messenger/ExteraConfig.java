package com.exteragram.messenger;

import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.utils.settings.SharedSettings;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** Player preferences stored separately from Hologram's other settings. */
public final class ExteraConfig {
    private ExteraConfig() { }
    private static SharedPreferences prefs() { return ApplicationLoader.applicationContext.getSharedPreferences("hologram_player", 0); }
    private static boolean bool(String key, boolean fallback) { return prefs().getBoolean(key, fallback); }
    private static void put(String key, boolean value) { prefs().edit().putBoolean(key, value).apply(); }
    private static int number(String key, int fallback) { return prefs().getInt(key, fallback); }
    private static void put(String key, int value) { prefs().edit().putInt(key, value).apply(); }
    public static boolean getNewPlayerStyle() { return SharedSettings.hologramMd3Player.get(); }
    public static boolean getPlayerCoverColors() { return bool("cover_colors", false); }
    public static void setPlayerCoverColors(boolean v) { put("cover_colors", v); }
    public static boolean getPlayerMiniCoverColors() { return bool("mini_cover_colors", false); }
    public static void setPlayerMiniCoverColors(boolean v) { put("mini_cover_colors", v); }
    public static boolean getLyricsOnline() { return bool("lyrics_online", false); }
    public static void setLyricsOnline(boolean v) { put("lyrics_online", v); }
    public static Set<String> getLyricsProviders() { return new HashSet<>(prefs().getStringSet("lyrics_providers", new HashSet<>(Arrays.asList("lrclib", "lrcmux")))); }
    public static void setLyricsProviders(Set<String> v) { prefs().edit().putStringSet("lyrics_providers", new HashSet<>(v)).apply(); }
    public static int getLyricsProgress() { return number("lyrics_progress", 1); }
    public static void setLyricsProgress(int v) { put("lyrics_progress", v); }
    public static int getLyricsSubtitle() { return number("lyrics_subtitle", 1); }
    public static void setLyricsSubtitle(int v) { put("lyrics_subtitle", v); }
    public static boolean getPlayerMotionCovers() { return bool("motion_covers", false); }
    public static void setPlayerMotionCovers(boolean v) { put("motion_covers", v); }
    public static boolean getPlayerSpotifyCanvas() { return bool("spotify_canvas", false); }
    public static void setPlayerSpotifyCanvas(boolean v) { put("spotify_canvas", v); }
    public static boolean getPlayerYandexCanvas() { return bool("yandex_canvas", false); }
    public static void setPlayerYandexCanvas(boolean v) { put("yandex_canvas", v); }
    public static boolean getPlayerRhythmBackground() { return bool("rhythm_background", true); }
    public static void setPlayerRhythmBackground(boolean v) { put("rhythm_background", v); }
    public static boolean getPlayerParticles() { return bool("particles", false); }
    public static void setPlayerParticles(boolean v) { put("particles", v); }
    public static boolean getPlayerSpeedPitch() { return bool("speed_pitch", false); }
    public static void setPlayerSpeedPitch(boolean v) { put("speed_pitch", v); }
    public static int getPlayerMode() { return number("player_mode", 0); }
    public static void setPlayerMode(int v) { put("player_mode", v); }
}
