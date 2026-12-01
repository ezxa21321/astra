package org.telegram.utils.settings;

import org.telegram.messenger.BuildConfig;
import org.telegram.ui.ActionBar.SimpleActionBarDoneButton;
import org.telegram.utils.recorder.round.RoundVideoSession;
import org.telegram.utils.recorder.audio.AudioRecordingSession;

public final class SharedSettings {

    public static final BooleanSetting experimentalSettingsAllowed =
        BooleanSetting.of("experimental_settings_allowed", BuildConfig.DEBUG_VERSION);

    public static final BooleanSetting audioRecorderV2Enabled =
        BooleanSetting.of("audio_recorder_v2_enabled", BuildConfig.DEBUG_VERSION);

    public static final EnumSetting<AudioRecordingSession.NoiseSuppression> audioRecorderNoiseSuppression =
        EnumSetting.of("audio_recorder_noise_suppression", AudioRecordingSession.NoiseSuppression.DISABLED);

    public static final BooleanSetting roundVideoCamera2Enabled =
        BooleanSetting.of("round_video_camera2_enabled", BuildConfig.DEBUG_VERSION);

    public static final EnumSetting<RoundVideoSession.OutputResolution> roundVideoOutputResolution =
        EnumSetting.of("round_video_output_resolution", RoundVideoSession.OutputResolution.P480);

    public static final EnumSetting<RoundVideoSession.CameraResolution> roundVideoCameraResolution =
        EnumSetting.of("round_video_camera_resolution", RoundVideoSession.CameraResolution.HIGH);

    public static final EnumSetting<RoundVideoSession.FrameRate> roundVideoFrameRate =
        EnumSetting.of("round_video_frame_rate", RoundVideoSession.FrameRate.FPS_30);

    public static final IntSetting roundVideoVideoBitrate =
        IntSetting.of("round_video_video_bitrate", 1_200_000);

    public static final BooleanSetting roundVideoComposition =
        BooleanSetting.of("round_video_composition", true);

    public static final EnumSetting<RoundVideoSession.CameraFacing> roundVideoLastCamera =
        EnumSetting.of("round_video_last_camera", RoundVideoSession.CameraFacing.FRONT);

    public static final EnumSetting<SimpleActionBarDoneButton.Style> headerDoneButtonStyle =
        EnumSetting.of("header_done_button_style", SimpleActionBarDoneButton.Style.GLASS);

    public static final EnumSetting<SimpleActionBarDoneButton.Shape> headerDoneButtonShape =
        EnumSetting.of("header_done_button_shape", SimpleActionBarDoneButton.Shape.TEXT);

    public static final BooleanSetting hologramHidePhoneNumber =
        BooleanSetting.of("hologram_hide_phone_number", false);

    public static final IntSetting hologramShowIdAndDc =
        IntSetting.of("hologram_show_id_and_dc", 0);

    public static final BooleanSetting hologramRelativeLastSeen =
        BooleanSetting.of("hologram_relative_last_seen", false);

    public static final BooleanSetting hologramMd3Player =
        BooleanSetting.of("hologram_md3_player", true);

    public static final BooleanSetting hologramMd3ProfileButtons =
        BooleanSetting.of("hologram_md3_profile_buttons", false);

    public static final BooleanSetting hologramMd3Loading =
        BooleanSetting.of("hologram_md3_loading", false);

    public static final BooleanSetting hologramMd3Slider =
        BooleanSetting.of("hologram_md3_slider", false);

    public static final BooleanSetting hologramMd3Switch =
        BooleanSetting.of("hologram_md3_switch", false);

    public static final BooleanSetting hologramMd3ChatHeader =
        BooleanSetting.of("hologram_md3_chat_header", false);

    public static final BooleanSetting hologramMd3Navigation =
        BooleanSetting.of("hologram_md3_navigation", false);

    public static final BooleanSetting hologramMd3FloatingButton =
        BooleanSetting.of("hologram_md3_floating_button", false);

    /** Returns true only when every currently implemented Hologram MD3 style is enabled. */
    public static boolean isHologramMd3Enabled() {
        return hologramMd3Player.get()
            && hologramMd3ProfileButtons.get()
            && hologramMd3Loading.get()
            && hologramMd3Slider.get()
            && hologramMd3Switch.get()
            && hologramMd3ChatHeader.get()
            && hologramMd3Navigation.get()
            && hologramMd3FloatingButton.get();
    }

    /** Enables or disables all Material 3 components currently supported by Hologram. */
    public static void setHologramMd3Enabled(boolean enabled) {
        hologramMd3Player.set(enabled);
        hologramMd3ProfileButtons.set(enabled);
        hologramMd3Loading.set(enabled);
        hologramMd3Slider.set(enabled);
        hologramMd3Switch.set(enabled);
        hologramMd3ChatHeader.set(enabled);
        hologramMd3Navigation.set(enabled);
        hologramMd3FloatingButton.set(enabled);
    }

    private SharedSettings() {
    }
}
