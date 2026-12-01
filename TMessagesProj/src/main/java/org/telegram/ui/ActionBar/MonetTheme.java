package org.telegram.ui.ActionBar;

import android.os.Build;
import android.util.SparseIntArray;

import androidx.annotation.RequiresApi;
import androidx.core.graphics.ColorUtils;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;

/**
 * Built-in Material You (Monet) themes for Hologram.
 * Colors are taken from the Android 12+ system palette; older Android versions use a fallback palette.
 * Both themes are based on night.attheme, then key colors are replaced with Monet tones.
 */
public final class MonetTheme {

    public static final String DARK_NAME = "Monet Dark";
    public static final String BLACK_NAME = "Monet Black";
    public static final String DARK_ASSET = "monet_dark.attheme";
    public static final String BLACK_ASSET = "monet_black.attheme";
    private static final String BASE_ASSET = "night.attheme";

    private static final int ACCENT1 = 0;
    private static final int ACCENT2 = 1;
    private static final int ACCENT3 = 2;
    private static final int NEUTRAL1 = 3;
    private static final int NEUTRAL2 = 4;

    private static final int[] SHADES = {0, 10, 50, 100, 200, 300, 400, 500, 600, 700, 800, 900, 1000};

    private static final int[][] FALLBACK = {
            {0xFFFFFFFF, 0xFFFCFCFF, 0xFFEEF0FF, 0xFFDAE2FF, 0xFFB2C5FF, 0xFF8AA9FA, 0xFF6F8EDD, 0xFF5574C1, 0xFF3B5BA5, 0xFF20438B, 0xFF002C71, 0xFF001849, 0xFF000000},
            {0xFFFFFFFF, 0xFFFCFCFF, 0xFFEEF0FF, 0xFFDCE2F9, 0xFFC0C6DC, 0xFFA4ABC1, 0xFF8A90A5, 0xFF70778B, 0xFF575E71, 0xFF404659, 0xFF2A3042, 0xFF151B2C, 0xFF000000},
            {0xFFFFFFFF, 0xFFFFFBFF, 0xFFFFEBF9, 0xFFFDD7FA, 0xFFE0BBDD, 0xFFC3A0C1, 0xFFA786A6, 0xFF8C6D8B, 0xFF715572, 0xFF583E5A, 0xFF402843, 0xFF2A132D, 0xFF000000},
            {0xFFFFFFFF, 0xFFFEFBFF, 0xFFF2F0F4, 0xFFE3E2E6, 0xFFC7C6CA, 0xFFABABAF, 0xFF909094, 0xFF76777A, 0xFF5D5E62, 0xFF46474A, 0xFF2F3033, 0xFF1B1B1F, 0xFF000000},
            {0xFFFFFFFF, 0xFFFEFBFF, 0xFFF0F0FA, 0xFFE2E2EC, 0xFFC5C6D0, 0xFFAAABB4, 0xFF8F909A, 0xFF757780, 0xFF5C5E67, 0xFF45464F, 0xFF2E3038, 0xFF1A1B23, 0xFF000000},
    };

    private MonetTheme() {
    }

    public static boolean isMonetAsset(String assetName) {
        return DARK_ASSET.equals(assetName) || BLACK_ASSET.equals(assetName);
    }

    public static boolean isMonetThemeName(String name) {
        return DARK_NAME.equals(name) || BLACK_NAME.equals(name);
    }

    /** Monet themes have no asset file of their own: their base colors come from night.attheme. */
    public static String resolveAssetName(String assetName) {
        return isMonetAsset(assetName) ? BASE_ASSET : assetName;
    }

    public static int getPreviewBackgroundColor(boolean amoled) {
        return amoled ? 0xFF000000 : get(NEUTRAL1, 900);
    }

    public static int getPreviewInColor(boolean amoled) {
        return amoled ? get(NEUTRAL1, 900) : get(NEUTRAL2, 800);
    }

    public static int getPreviewOutColor() {
        return get(ACCENT1, 200);
    }

    private static int get(int palette, int shade) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            try {
                int id = getSystemColorId(palette, shade);
                if (id != 0) {
                    return ApplicationLoader.applicationContext.getColor(id);
                }
            } catch (Exception e) {
                FileLog.e(e);
            }
        }
        for (int i = 0; i < SHADES.length; i++) {
            if (SHADES[i] == shade) {
                return FALLBACK[palette][i];
            }
        }
        return 0xFF000000;
    }

    @RequiresApi(Build.VERSION_CODES.S)
    private static int getSystemColorId(int palette, int shade) {
        switch (palette) {
            case ACCENT1:
                switch (shade) {
                    case 0: return android.R.color.system_accent1_0;
                    case 10: return android.R.color.system_accent1_10;
                    case 50: return android.R.color.system_accent1_50;
                    case 100: return android.R.color.system_accent1_100;
                    case 200: return android.R.color.system_accent1_200;
                    case 300: return android.R.color.system_accent1_300;
                    case 400: return android.R.color.system_accent1_400;
                    case 500: return android.R.color.system_accent1_500;
                    case 600: return android.R.color.system_accent1_600;
                    case 700: return android.R.color.system_accent1_700;
                    case 800: return android.R.color.system_accent1_800;
                    case 900: return android.R.color.system_accent1_900;
                    case 1000: return android.R.color.system_accent1_1000;
                }
                break;
            case ACCENT2:
                switch (shade) {
                    case 0: return android.R.color.system_accent2_0;
                    case 10: return android.R.color.system_accent2_10;
                    case 50: return android.R.color.system_accent2_50;
                    case 100: return android.R.color.system_accent2_100;
                    case 200: return android.R.color.system_accent2_200;
                    case 300: return android.R.color.system_accent2_300;
                    case 400: return android.R.color.system_accent2_400;
                    case 500: return android.R.color.system_accent2_500;
                    case 600: return android.R.color.system_accent2_600;
                    case 700: return android.R.color.system_accent2_700;
                    case 800: return android.R.color.system_accent2_800;
                    case 900: return android.R.color.system_accent2_900;
                    case 1000: return android.R.color.system_accent2_1000;
                }
                break;
            case ACCENT3:
                switch (shade) {
                    case 0: return android.R.color.system_accent3_0;
                    case 10: return android.R.color.system_accent3_10;
                    case 50: return android.R.color.system_accent3_50;
                    case 100: return android.R.color.system_accent3_100;
                    case 200: return android.R.color.system_accent3_200;
                    case 300: return android.R.color.system_accent3_300;
                    case 400: return android.R.color.system_accent3_400;
                    case 500: return android.R.color.system_accent3_500;
                    case 600: return android.R.color.system_accent3_600;
                    case 700: return android.R.color.system_accent3_700;
                    case 800: return android.R.color.system_accent3_800;
                    case 900: return android.R.color.system_accent3_900;
                    case 1000: return android.R.color.system_accent3_1000;
                }
                break;
            case NEUTRAL1:
                switch (shade) {
                    case 0: return android.R.color.system_neutral1_0;
                    case 10: return android.R.color.system_neutral1_10;
                    case 50: return android.R.color.system_neutral1_50;
                    case 100: return android.R.color.system_neutral1_100;
                    case 200: return android.R.color.system_neutral1_200;
                    case 300: return android.R.color.system_neutral1_300;
                    case 400: return android.R.color.system_neutral1_400;
                    case 500: return android.R.color.system_neutral1_500;
                    case 600: return android.R.color.system_neutral1_600;
                    case 700: return android.R.color.system_neutral1_700;
                    case 800: return android.R.color.system_neutral1_800;
                    case 900: return android.R.color.system_neutral1_900;
                    case 1000: return android.R.color.system_neutral1_1000;
                }
                break;
            case NEUTRAL2:
                switch (shade) {
                    case 0: return android.R.color.system_neutral2_0;
                    case 10: return android.R.color.system_neutral2_10;
                    case 50: return android.R.color.system_neutral2_50;
                    case 100: return android.R.color.system_neutral2_100;
                    case 200: return android.R.color.system_neutral2_200;
                    case 300: return android.R.color.system_neutral2_300;
                    case 400: return android.R.color.system_neutral2_400;
                    case 500: return android.R.color.system_neutral2_500;
                    case 600: return android.R.color.system_neutral2_600;
                    case 700: return android.R.color.system_neutral2_700;
                    case 800: return android.R.color.system_neutral2_800;
                    case 900: return android.R.color.system_neutral2_900;
                    case 1000: return android.R.color.system_neutral2_1000;
                }
                break;
        }
        return 0;
    }

    private static int alpha(int color, int alpha) {
        return ColorUtils.setAlphaComponent(color, alpha);
    }

    private static int blend(int color1, int color2, float ratio) {
        return ColorUtils.blendARGB(color1, color2, ratio);
    }

    /** Replaces night.attheme colors with Monet tones. amoled = true gives the pure black variant. */
    public static void apply(SparseIntArray colors, boolean amoled) {
        final int black = 0xFF000000;

        final int primary = get(ACCENT1, 200);
        final int onPrimary = get(ACCENT1, 800);
        final int primaryContainer = get(ACCENT1, 700);
        final int onPrimaryContainer = get(ACCENT1, 100);
        final int outBubble = get(ACCENT1, 700);
        final int outBubbleSelected = get(ACCENT1, 600);
        final int outText = get(ACCENT1, 50);
        final int outAccent = get(ACCENT1, 100);

        final int onSurface = get(NEUTRAL1, 50);
        final int onSurfaceSoft = get(NEUTRAL1, 100);
        final int onSurfaceVariant = get(NEUTRAL2, 200);
        final int secondaryText = get(NEUTRAL2, 300);
        final int mutedCounter = get(NEUTRAL2, 600);

        final int surface = amoled ? black : get(NEUTRAL1, 900);
        final int gap = amoled ? black : blend(get(NEUTRAL1, 900), black, 0.35f);
        final int card = amoled ? black : blend(get(NEUTRAL1, 900), get(NEUTRAL2, 800), 0.3f);
        final int container = amoled ? get(NEUTRAL1, 900) : blend(get(NEUTRAL1, 900), get(NEUTRAL2, 800), 0.65f);
        final int inBubble = amoled ? get(NEUTRAL1, 900) : get(NEUTRAL2, 800);
        final int inBubbleSelected = get(NEUTRAL2, 700);
        final int divider = amoled ? get(NEUTRAL1, 900) : blend(card, get(NEUTRAL2, 600), 0.35f);

        // Backgrounds
        colors.put(Theme.key_windowBackgroundWhite, card);
        colors.put(Theme.key_windowBackgroundGray, gap);
        colors.put(Theme.key_graySection, gap);
        colors.put(Theme.key_divider, divider);
        colors.put(Theme.key_listSelector, alpha(onSurfaceSoft, 0x14));
        colors.put(Theme.key_dialogBackground, container);
        colors.put(Theme.key_chats_menuBackground, card);
        colors.put(Theme.key_chats_menuTopBackground, surface);
        colors.put(Theme.key_chats_menuTopBackgroundCats, primaryContainer);
        colors.put(Theme.key_avatar_backgroundActionBarBlue, surface);

        // Action bar
        colors.put(Theme.key_actionBarDefault, surface);
        colors.put(Theme.key_actionBarActionModeDefault, surface);
        colors.put(Theme.key_actionBarDefaultIcon, onSurfaceSoft);
        colors.put(Theme.key_actionBarDefaultTitle, onSurface);
        colors.put(Theme.key_actionBarDefaultSelector, alpha(onSurfaceSoft, 0x20));
        colors.put(Theme.key_actionBarDefaultSubmenuBackground, container);
        colors.put(Theme.key_actionBarTabActiveText, primary);
        colors.put(Theme.key_actionBarTabLine, primary);

        // Text and accents
        colors.put(Theme.key_windowBackgroundWhiteBlackText, onSurface);
        colors.put(Theme.key_windowBackgroundWhiteGrayText, secondaryText);
        colors.put(Theme.key_windowBackgroundWhiteGrayText2, secondaryText);
        colors.put(Theme.key_windowBackgroundWhiteBlueText, primary);
        colors.put(Theme.key_windowBackgroundWhiteBlueText4, primary);
        colors.put(Theme.key_windowBackgroundWhiteBlueHeader, primary);
        colors.put(Theme.key_windowBackgroundWhiteLinkText, primary);
        colors.put(Theme.key_windowBackgroundWhiteValueText, primary);
        colors.put(Theme.key_switchTrackChecked, primary);
        colors.put(Theme.key_switch2TrackChecked, primary);
        colors.put(Theme.key_checkboxSquareBackground, primary);
        colors.put(Theme.key_radioBackgroundChecked, primary);
        colors.put(Theme.key_fastScrollActive, primary);
        colors.put(Theme.key_dialogTextBlue, primary);
        colors.put(Theme.key_dialogButton, primary);
        colors.put(Theme.key_featuredStickers_addButton, primary);
        colors.put(Theme.key_profile_actionBackground, primaryContainer);
        colors.put(Theme.key_profile_actionIcon, onPrimaryContainer);

        // Chat list
        colors.put(Theme.key_chats_name, onSurface);
        colors.put(Theme.key_chats_message, onSurfaceVariant);
        colors.put(Theme.key_chats_unreadCounter, primary);
        colors.put(Theme.key_chats_unreadCounterText, onPrimary);
        colors.put(Theme.key_chats_unreadCounterMuted, mutedCounter);
        colors.put(Theme.key_chats_sentCheck, primary);
        colors.put(Theme.key_chats_sentReadCheck, primary);
        colors.put(Theme.key_chats_verifiedBackground, primary);
        colors.put(Theme.key_chats_tabUnreadActiveBackground, primary);
        colors.put(Theme.key_chats_actionBackground, primaryContainer);
        colors.put(Theme.key_chats_actionPressedBackground, outBubbleSelected);
        colors.put(Theme.key_chats_actionIcon, onPrimaryContainer);
        colors.put(Theme.key_chats_menuName, onSurface);
        colors.put(Theme.key_chats_menuPhone, onSurfaceVariant);
        colors.put(Theme.key_chats_menuItemText, onSurfaceSoft);
        colors.put(Theme.key_chats_menuItemIcon, onSurfaceVariant);

        // Chat background and input panel
        colors.put(Theme.key_chat_wallpaper, amoled ? black : gap);
        colors.put(Theme.key_chat_wallpaper_gradient_to1, 0);
        colors.put(Theme.key_chat_wallpaper_gradient_to2, 0);
        colors.put(Theme.key_chat_wallpaper_gradient_to3, 0);
        colors.put(Theme.key_chat_messagePanelBackground, container);
        colors.put(Theme.key_chat_messagePanelText, onSurface);
        colors.put(Theme.key_chat_messagePanelIcons, secondaryText);
        colors.put(Theme.key_chat_messagePanelSend, primary);
        colors.put(Theme.key_chat_messagePanelVoiceBackground, primary);
        colors.put(Theme.key_chat_recordedVoiceBackground, primary);
        colors.put(Theme.key_chat_emojiPanelBackground, container);
        colors.put(Theme.key_chat_goDownButton, container);
        colors.put(Theme.key_chat_topPanelLine, primary);
        colors.put(Theme.key_chat_replyPanelLine, primary);
        colors.put(Theme.key_chat_fieldOverlayText, primary);
        colors.put(Theme.key_chat_status, primary);
        colors.put(Theme.key_chat_selectedBackground, alpha(primary, 0x26));
        colors.put(Theme.key_chat_unreadMessagesStartBackground, container);

        // Incoming bubbles
        colors.put(Theme.key_chat_inBubble, inBubble);
        colors.put(Theme.key_chat_inBubbleSelected, inBubbleSelected);
        colors.put(Theme.key_chat_inBubbleShadow, 0);
        colors.put(Theme.key_chat_messageTextIn, onSurface);
        colors.put(Theme.key_chat_messageLinkIn, primary);
        colors.put(Theme.key_chat_inTimeText, secondaryText);
        colors.put(Theme.key_chat_inReplyLine, primary);
        colors.put(Theme.key_chat_inReplyNameText, primary);
        colors.put(Theme.key_chat_inForwardedNameText, primary);
        colors.put(Theme.key_chat_inPreviewLine, primary);
        colors.put(Theme.key_chat_inSiteNameText, primary);
        colors.put(Theme.key_chat_inInstant, primary);
        colors.put(Theme.key_chat_inLoader, primary);
        colors.put(Theme.key_chat_inMediaIcon, inBubble);
        colors.put(Theme.key_chat_inAudioSeekbarFill, primary);
        colors.put(Theme.key_chat_inVoiceSeekbarFill, primary);

        // Outgoing bubbles (solid, no gradient)
        colors.put(Theme.key_chat_outBubble, outBubble);
        colors.put(Theme.key_chat_outBubbleSelected, outBubbleSelected);
        colors.put(Theme.key_chat_outBubbleShadow, 0);
        colors.put(Theme.key_chat_outBubbleGradient1, 0);
        colors.put(Theme.key_chat_outBubbleGradient2, 0);
        colors.put(Theme.key_chat_outBubbleGradient3, 0);
        colors.put(Theme.key_chat_outBubbleGradientAnimated, 0);
        colors.put(Theme.key_chat_messageTextOut, outText);
        colors.put(Theme.key_chat_messageLinkOut, outAccent);
        colors.put(Theme.key_chat_outLinkSelectBackground, alpha(outAccent, 0x33));
        colors.put(Theme.key_chat_outTimeText, alpha(outAccent, 0xB3));
        colors.put(Theme.key_chat_outTimeSelectedText, alpha(outAccent, 0xB3));
        colors.put(Theme.key_chat_outViews, alpha(outAccent, 0xB3));
        colors.put(Theme.key_chat_outViewsSelected, alpha(outAccent, 0xB3));
        colors.put(Theme.key_chat_outMenu, alpha(outAccent, 0xB3));
        colors.put(Theme.key_chat_outMenuSelected, alpha(outAccent, 0xB3));
        colors.put(Theme.key_chat_outSentCheck, outAccent);
        colors.put(Theme.key_chat_outSentCheckSelected, outAccent);
        colors.put(Theme.key_chat_outSentCheckRead, outAccent);
        colors.put(Theme.key_chat_outSentCheckReadSelected, outAccent);
        colors.put(Theme.key_chat_outReplyLine, outAccent);
        colors.put(Theme.key_chat_outReplyNameText, outAccent);
        colors.put(Theme.key_chat_outReplyMessageText, outText);
        colors.put(Theme.key_chat_outForwardedNameText, outAccent);
        colors.put(Theme.key_chat_outPreviewLine, outAccent);
        colors.put(Theme.key_chat_outSiteNameText, outAccent);
        colors.put(Theme.key_chat_outInstant, outAccent);
        colors.put(Theme.key_chat_outPreviewInstantText, outAccent);
        colors.put(Theme.key_chat_outLoader, outAccent);
        colors.put(Theme.key_chat_outLoaderSelected, outText);
        colors.put(Theme.key_chat_outMediaIcon, outBubble);
        colors.put(Theme.key_chat_outMediaIconSelected, outBubbleSelected);
        colors.put(Theme.key_chat_outFileNameText, outText);
        colors.put(Theme.key_chat_outFileInfoText, alpha(outAccent, 0xB3));
        colors.put(Theme.key_chat_outVenueInfoText, alpha(outAccent, 0xB3));
        colors.put(Theme.key_chat_outAudioTitleText, outText);
        colors.put(Theme.key_chat_outAudioPerformerText, outAccent);
        colors.put(Theme.key_chat_outAudioDurationText, alpha(outAccent, 0xB3));
        colors.put(Theme.key_chat_outAudioSeekbar, alpha(outAccent, 0x4D));
        colors.put(Theme.key_chat_outAudioSeekbarFill, outAccent);
        colors.put(Theme.key_chat_outVoiceSeekbar, alpha(outAccent, 0x4D));
        colors.put(Theme.key_chat_outVoiceSeekbarSelected, alpha(outAccent, 0x66));
        colors.put(Theme.key_chat_outVoiceSeekbarFill, outAccent);
    }
}
