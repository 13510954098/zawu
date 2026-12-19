package com.bytedance.android.livesdk.live.extension.plugin.api.livepusher;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes17.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\b\u001a\u00020\tH&J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH&J\u001a\u0010\r\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0003H&¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/live/extension/plugin/api/livepusher/ILiveWrappedTEBundle;", "", "getInt", "", "key", "", "getLong", "", "release", "", "setBool", "value", "", "setInt", "Companion", "live_extension_plugin_api_saasRelease"}, k = 1, mv = {1, 4, 3})
public interface ILiveWrappedTEBundle {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int kAudioBitWidth16Bit = 16;
    public static final int kAudioBitWidth8Bit = 8;
    public static final int kAudioBitWidthUnknown = 0;
    public static final int kAudioChannelMono = 1;
    public static final int kAudioChannelStereo = 2;
    public static final int kAudioChannelUnknown = 0;

    @NotNull
    public static final String kAudioCodecAAC = "audio/aac";

    @NotNull
    public static final String kAudioCodecDummy = "audio/dummy";

    @NotNull
    public static final String kAudioCodecFAAC = "audio/faac";

    @NotNull
    public static final String kAudioCodecIESFdkAac = "audio/IESfdk-aac";

    @NotNull
    public static final String kAudioCodecMediaCodecAac = "audio/mp4a-latm";

    @NotNull
    public static final String kAudioCoreFAACPLugin = "audio/fdkaac-plugin";
    public static final int kAudioHEProfile = 3;
    public static final int kAudioHEV2Profile = 4;
    public static final int kAudioLTPProfile = 2;
    public static final int kAudioLowProfile = 1;
    public static final int kAudioMainProfile = 0;
    public static final int kAudioProfileUnknown = -1;
    public static final int kAudioSample16K = 16000;
    public static final int kAudioSample32K = 32000;
    public static final int kAudioSample44K = 44100;
    public static final int kAudioSample8K = 8000;
    public static final int kAudioSampleUnknown = 0;
    public static final int kEncoderOutputFormatAVPacket = 1;
    public static final int kEncoderOutputFormatDefault = 0;

    @NotNull
    public static final String kKeyAecAutoSwitch = "audio_aec_auto_switch";

    @NotNull
    public static final String kKeyAudioBitWidth = "audio_bit_width";

    @NotNull
    public static final String kKeyAudioBitrate = "audio_bit_rate";

    @NotNull
    public static final String kKeyAudioCalDBSwitch = "audio_db_cal_switch";

    @NotNull
    public static final String kKeyAudioChannels = "audio_channels";

    @NotNull
    public static final String kKeyAudioCodecType = "audio_type";

    @NotNull
    public static final String kKeyAudioHardware = "audio_enable_accelera";

    @NotNull
    public static final String kKeyAudioProfileLevel = "audio_profileLevel";

    @NotNull
    public static final String kKeyAudioSampleHz = "audio_sample";

    @NotNull
    public static final String kKeyAudioSamplePerChannel = "audio_sample_per_Channel";

    @NotNull
    public static final String kKeyAudioVariableBitrateMode = "audio_variable_bitrate_mode";

    @NotNull
    public static final String kKeyAudioVariableBitrateSwitch = "audio_variable_bitrate_switch";

    @NotNull
    public static final String kKeyBWProbeAimLevel = "upload_bw_probe_aim_level";

    @NotNull
    public static final String kKeyBWProbeBottomLevel = "upload_bw_probe_bottom_level";

    @NotNull
    public static final String kKeyBWProbeEnableHighBwOpt = "upload_bw_probe_enable_high_bw_opt";

    @NotNull
    public static final String kKeyBWProbeEnableHighRttOpt = "upload_bw_probe_enable_high_rtt_opt";

    @NotNull
    public static final String kKeyBWProbeEnableShortProbeOpt = "upload_bw_probe_enable_short_probe_opt";

    @NotNull
    public static final String kKeyBWProbeHighBwThresholdKbps = "upload_bw_probe_high_bw_threshold_kbps";

    @NotNull
    public static final String kKeyBWProbeHighRttRatio = "upload_bw_probe_high_rtt_ratio";

    @NotNull
    public static final String kKeyBWProbeHighRttThresholdMS = "upload_bw_probe_high_rtt_threshold_ms";

    @NotNull
    public static final String kKeyBWProbeLogInterval = "upload_bw_probe_log_interval";

    @NotNull
    public static final String kKeyBWProbeLogIntervalMS = "upload_bw_probe_log_interval_ms";

    @NotNull
    public static final String kKeyBWProbeRemoveCountDown = "upload_bw_probe_remove_count_down";

    @NotNull
    public static final String kKeyBWProbeRemoveCountTop = "upload_bw_probe_remove_count_top";

    @NotNull
    public static final String kKeyBWProbeReportBbrInfo = "upload_bw_probe_report_bbr_info";

    @NotNull
    public static final String kKeyBWProbeSuggestProtocol = "upload_bw_probe_suggest_protocol";

    @NotNull
    public static final String kKeyBWProbeUsefulThreshCount = "upload_bw_probe_useful_sample_count";

    @NotNull
    public static final String kKeyBWTestTime = "upload_bw_test_time";

    @NotNull
    public static final String kKeyBWTestTimeMS = "upload_bw_test_time_ms";

    @NotNull
    public static final String kKeyBottomLine540p = "bottom_line_540p";

    @NotNull
    public static final String kKeyBottomLine540pBwe = "bottom_line_540p_bwe";

    @NotNull
    public static final String kKeyBottomLine720p = "bottom_line_720p";

    @NotNull
    public static final String kKeyBottomLine720pBwe = "bottom_line_720p_bwe";

    @NotNull
    public static final String kKeyBwestBseBwStrategyParams = "bwestBaseBwStrategy_params";

    @NotNull
    public static final String kKeyByteVC1ISizeFactor = "bytevc1_i_size_factor";

    @NotNull
    public static final String kKeyByteVC1MosaicIssueOptimizeLevel = "bytevc1_mosaic_issue_optimize_level";

    @NotNull
    public static final String kKeyByteVC1Preset = "bytevc1_preset";

    @NotNull
    public static final String kKeyChangeEncodeFpsThreshold = "change_encode_fps_threshold";

    @NotNull
    public static final String kKeyCheckEncodeFpsInterval = "check_encode_fps_interval";

    @NotNull
    public static final String kKeyDelayStasEnable = "estream_transport_delay_enable";

    @NotNull
    public static final String kKeyDropAdaptCheckInterval = "video_adapter_drop_adapt_check_interval";

    @NotNull
    public static final String kKeyDropAdaptMaxFluFps = "video_adapter_drop_adapt_max_flu_fps";

    @NotNull
    public static final String kKeyEnableRtmpConnectRedirect = "enable_rtmp_connect_redirect";

    @NotNull
    public static final String kKeyEnableRtmpSendRedirect = "enable_rtmp_send_redirect";

    @NotNull
    public static final String kKeyEncoderOutputFormat = "encoder_output_fmt";

    @NotNull
    public static final String kKeyFixDuplicateRegisterError = "FixDuplicateRegisterError";

    @NotNull
    public static final String kKeyGuardTransportSetupUri = "rtmp_guard_setup_uri";

    @NotNull
    public static final String kKeyHitNodeOptimize = "hit_node_optimize";

    @NotNull
    public static final String kKeyKcpParams = "kcp_params";

    @NotNull
    public static final String kKeyLiveAuthString = "live_auth_string";

    @NotNull
    public static final String kKeyLiveIoSettings = "liveio_settings";

    @NotNull
    public static final String kKeyNetworkDetectFixDestroyIssue = "fix_destroy_issue";

    @NotNull
    public static final String kKeyNtpServers = "ntp_servers";

    @NotNull
    public static final String kKeyOesTextureFrame = "oes_texture_frame";

    @NotNull
    public static final String kKeyPSNREnable = "estream_psnr_enable";

    @NotNull
    public static final String kKeyPSNRLowerLimit = "psnr_lower_limit";

    @NotNull
    public static final String kKeyPSNRReportFrameSpec = "psnr_report_frame_spec";

    @NotNull
    public static final String kKeyPSNRReportList = "psnr_report_list";

    @NotNull
    public static final String kKeyPSNRStatisticsFrames = "psnr_statistic_frames";

    @NotNull
    public static final String kKeyPSNRStatisticsPeriodSeconds = "psnr_statistic_period_seconds";

    @NotNull
    public static final String kKeyPSNRUseByteVC0Psnr = "psnr_use_bytevc0_psnr";

    @NotNull
    public static final String kKeyPSNRUseByteVC1Psnr = "psnr_use_bytevc1_psnr";

    @NotNull
    public static final String kKeyPacketSendValidTimeHybridThreshMS = "packet_send_valid_time_hybrid_thresh_ms";

    @NotNull
    public static final String kKeyPacketSendValidTimeMS = "packet_send_valid_time_ms";

    @NotNull
    public static final String kKeyPacketSendValidTimeProberThreshMS = "packet_send_valid_time_prober_thresh_ms";

    @NotNull
    public static final String kKeyPrePushStreamBitrate = "pre_push_stream_bitrate";

    @NotNull
    public static final String kKeyPrePushStreamDropFrameRange = "pre_push_stream_drop_frame_range";

    @NotNull
    public static final String kKeyPrePushStreamFps = "pre_push_stream_fps";

    @NotNull
    public static final String kKeyPrePushStreamThreshold = "pre_push_stream_threshold";

    @NotNull
    public static final String kKeyQosId = "qos_id";

    @NotNull
    public static final String kKeyQuicParams = "quic_params";

    @NotNull
    public static final String kKeyRTMPAudioBitrate = "rtmp_init_audio_bitrate";

    @NotNull
    public static final String kKeyRTMPBwEstStrategy = "rtmp_bw_est_strategy";

    @NotNull
    public static final String kKeyRTMPINITVideoBitrate = "rtmp_init_video_bitrate";

    @NotNull
    public static final String kKeyRTMPMAXVideoBitrate = "rtmp_max_video_bitrate";

    @NotNull
    public static final String kKeyRTMPMINVideoBitrate = "rtmp_min_video_bitrate";

    @NotNull
    public static final String kKeyRTMPTcUrl = "rtmp_tc_url";

    @NotNull
    public static final String kKeyRcBitrateEnablePsnr = "rc_bitrate_enable_psnr";

    @NotNull
    public static final String kKeyRcBitrateEntrance = "rc_bitrate_entrance";

    @NotNull
    public static final String kKeyRealUrl = "real_url";

    @NotNull
    public static final String kKeyRtmNetBadInterval = "rtm_network_bad_interval";

    @NotNull
    public static final String kKeyRtmNetBadLos = "rtm_network_bad_los";

    @NotNull
    public static final String kKeyRtmNetBadRtt = "rtm_network_bad_rtt";

    @NotNull
    public static final String kKeyRtmNetPoorInterval = "rtm_network_poor_interval";

    @NotNull
    public static final String kKeyRtmNetPoorLos = "rtm_network_poor_los";

    @NotNull
    public static final String kKeyRtmNetPoorRtt = "rtm_network_poor_rtt";

    @NotNull
    public static final String kKeyRtmNetReport = "rtm_network_report_enable";

    @NotNull
    public static final String kKeyRtmSendPacketProtect = "rtm_send_packet_protect";

    @NotNull
    public static final String kKeyRtmStatInterval = "rtm_stat_interval";

    @NotNull
    public static final String kKeyRtmpCacheCfgParams = "rtmp_cache_cfg";

    @NotNull
    public static final String kKeyRtsBweThreshhold = "rts_bwe_threshhold";

    @NotNull
    public static final String kKeyRtsConfig = "rts_config";

    @NotNull
    public static final String kKeyRtsEnalbeDtls = "rts_enable_dtls";

    @NotNull
    public static final String kKeyRtsEngineConfig = "rts_engine_cfg";

    @NotNull
    public static final String kKeyRtsHttpPort = "rts_http_port";

    @NotNull
    public static final String kKeyRtsHttpTimeout = "rts_http_timeout";

    @NotNull
    public static final String kKeyRtsPushQuery = "rts_push_query";

    @NotNull
    public static final String kKeySITIEnable = "estream_siti_enable";

    @NotNull
    public static final String kKeySeiNtpTimeShift = "sei_ntp_time_shift";

    @NotNull
    public static final String kKeySessionId = "session_id";

    @NotNull
    public static final String kKeyTransportEnableNewUpdateSendCacheConfig = "transport_enable_new_update_send_cache_config";

    @NotNull
    public static final String kKeyTransportProtocol = "push_protocol";

    @NotNull
    public static final String kKeyVfrSupportedRatio = "vfr_supported_ratio";

    @NotNull
    public static final String kKeyVideoAdapterCropH = "video_adapter_crop_h";

    @NotNull
    public static final String kKeyVideoAdapterCropMode = "video_adapter_crop_mode";

    @NotNull
    public static final String kKeyVideoAdapterCropW = "video_adapter_crop_w";

    @NotNull
    public static final String kKeyVideoAdapterCropX = "video_adapter_crop_x";

    @NotNull
    public static final String kKeyVideoAdapterCropY = "video_adapter_crop_y";

    @NotNull
    public static final String kKeyVideoAdapterDisableDropFrame = "video_adapter_disable_drop_frame";

    @NotNull
    public static final String kKeyVideoAdapterEnableDropAdapt = "video_adapter_enable_drop_adapt";

    @NotNull
    public static final String kKeyVideoAdapterEnableSmooth = "video_adapter_enable_smooth";

    @NotNull
    public static final String kKeyVideoAdapterExtFps = "video_adapter_ext_fps";

    @NotNull
    public static final String kKeyVideoAdapterUsingAdaptedXY = "video_adapter_using_adapted_xy";

    @NotNull
    public static final String kKeyVideoBFrameBitrateRatio = "bFrameBitrateRatio";

    @NotNull
    public static final String kKeyVideoBitrate = "video_bitrate";

    @NotNull
    public static final String kKeyVideoBitrateAdjustFreq = "bitrate_adjust_freq";

    @NotNull
    public static final String kKeyVideoBitrateRatio = "bitrateRatio";

    @NotNull
    public static final String kKeyVideoCAECategory = "video_cae_category";

    @NotNull
    public static final String kKeyVideoCaptureFps = "video_cap_fps";

    @NotNull
    public static final String kKeyVideoCodecType = "video_type";

    @NotNull
    public static final String kKeyVideoConfigurationType = "configuration_type";

    @NotNull
    public static final String kKeyVideoConstantTimePeriodGop = "video_const_time_period_gop";

    @NotNull
    public static final String kKeyVideoEnableBFrame = "enableBFrame";

    @NotNull
    public static final String kKeyVideoEnableHardEncBFrame = "video_enable_hard_enc_bframe";

    @NotNull
    public static final String kKeyVideoEnableNtp = "video_enable_ntp";

    @NotNull
    public static final String kKeyVideoEnableSeiCallback = "video_enable_sei_callback";

    @NotNull
    public static final String kKeyVideoEncodeMaxSubLayersMinus1 = "max_sub_layers_minus1";

    @NotNull
    public static final String kKeyVideoEncodePerfPrior = "video_encode_perf_prior";

    @NotNull
    public static final String kKeyVideoEncoderGetFrameQP = "video_encoder_get_frame_qp";

    @NotNull
    public static final String kKeyVideoEncoderOesResetThread = "video_encoder_oes_reset_thread";

    @NotNull
    public static final String kKeyVideoEncoderStrategy = "videoEncoderStrategy";

    @NotNull
    public static final String kKeyVideoFixHWEncDts = "video_fix_hardware_enc_dts";

    @NotNull
    public static final String kKeyVideoFps = "video_fps";

    @NotNull
    public static final String kKeyVideoFpsParamForEncode = "video_fps_param_for_encode";

    @NotNull
    public static final String kKeyVideoFrameDetectColorRatioUV = "uv_color_ratio";

    @NotNull
    public static final String kKeyVideoFrameDetectColorRatioY = "y_color_ratio";

    @NotNull
    public static final String kKeyVideoFrameDetectReportDetectCount = "report_detect_count";

    @NotNull
    public static final String kKeyVideoFrameRateMode = "frame_rate_mode";

    @NotNull
    public static final String kKeyVideoGOP = "video_gop";

    @NotNull
    public static final String kKeyVideoHardEncBitrateMode = "video_hard_enc_bitrate_mode";

    @NotNull
    public static final String kKeyVideoHardware = "video_enable_accelera";

    @NotNull
    public static final String kKeyVideoHeight = "video_height";

    @NotNull
    public static final String kKeyVideoIsYuvFrame = "video_is_yuv_frame";

    @NotNull
    public static final String kKeyVideoLossless = "video_lossless_encode";

    @NotNull
    public static final String kKeyVideoMarkLayeredBFrame = "video_mark_layered_bframe";

    @NotNull
    public static final String kKeyVideoMaxBitrate = "video_max_bitrate";

    @NotNull
    public static final String kKeyVideoMaxTimePeriodGopSec = "video_gop_sec_max";

    @NotNull
    public static final String kKeyVideoMinBitrate = "video_min_bitrate";

    @NotNull
    public static final String kKeyVideoNoDropFrame = "video_no_drop_frame";

    @NotNull
    public static final String kKeyVideoProfileLevel = "video_profileLevel";

    @NotNull
    public static final String kKeyVideoQPRangeSwitch = "enable_video_qp_range";

    @NotNull
    public static final String kKeyVideoQPSettings = "video_qp_settings";

    @NotNull
    public static final String kKeyVideoROIAssetDir = "roi_asset_dir";

    @NotNull
    public static final String kKeyVideoROIBitrateRatio = "roi_bitrate_ratio";

    @NotNull
    public static final String kKeyVideoROIOn = "roi_on";

    @NotNull
    public static final String kKeyVideoROIQP = "roi_qp";

    @NotNull
    public static final String kKeyVideoROISettings = "roi_settings";

    @NotNull
    public static final String kKeyVideoROIStretch = "roi_stretch";

    @NotNull
    public static final String kKeyVideoSoftwareEncoderBitRateRatioMaxtoDefault = "software_encoder_bitrate_ratio_max_to_default";

    @NotNull
    public static final String kKeyVideoSoftwareEncoderBitRateRatioMintoDefault = "software_encoder_bitrate_ratio_min_to_default";

    @NotNull
    public static final String kKeyVideoSoftwareEncoderMinMaxBitrateAdjust = "software_encoder_min_max_bitrate_adjust";

    @NotNull
    public static final String kKeyVideoWidth = "video_width";

    @NotNull
    public static final String kNetworkDetectEnable = "enable_network_detect";

    @NotNull
    public static final String kNetworkDetectEnableIPv6 = "enable_ipv6";

    @NotNull
    public static final String kNetworkDetectEnablePingTarget = "enable_ping_target";

    @NotNull
    public static final String kNetworkDetectFirstTTL = "first_ttl";

    @NotNull
    public static final String kNetworkDetectMaxIntervalMs = "max_detect_interval";

    @NotNull
    public static final String kNetworkDetectMaxTTL = "max_ttl";

    @NotNull
    public static final String kNetworkDetectMinIntervalMs = "min_detect_interval";

    @NotNull
    public static final String kNetworkDetectPingProbeCount = "ping_probe_count";

    @NotNull
    public static final String kNetworkDetectProbesPerHop = "probes_per_hop";

    @NotNull
    public static final String kNetworkDetectProbesTimeoutMs = "probe_timeout_ms";

    @NotNull
    public static final String kRtmpTcpCork = "rtmp_tcp_cork";
    public static final int kValueVideoInvalidQP = -100;
    public static final int kValueVideoROIOn = 1;
    public static final int kVideoBaselineProfile = 1;
    public static final int kVideoByteVC1HighProfile = 5;
    public static final int kVideoByteVC1MainProfile = 4;

    @NotNull
    public static final String kVideoCodecByteVC0 = "video/bytevc0";

    @NotNull
    public static final String kVideoCodecByteVC1 = "video/bytevc1";

    @NotNull
    public static final String kVideoCodecByteVC1Plugin = "video/plugin_bytevc1";

    @NotNull
    public static final String kVideoCodecDummy = "video/dummy";

    @NotNull
    public static final String kVideoCodecH264 = "video/avc";

    @NotNull
    public static final String kVideoCodecH264Plugin = "video/plugin_avc";

    @NotNull
    public static final String kVideoCodecIESX264 = "video/IESx264";

    @NotNull
    public static final String kVideoCodecOpenH264 = "video/svc";
    public static final int kVideoEncodeBitrateModeCBR = 2;
    public static final int kVideoEncodeBitrateModeCQ = 0;
    public static final int kVideoEncodeBitrateModeVBR = 1;

    @NotNull
    public static final String kVideoEncoderByteVC0 = "bytevc0";

    @NotNull
    public static final String kVideoEncoderByteVC1 = "bytevc1";
    public static final int kVideoEncoderEncodeFailed = -2;
    public static final int kVideoEncoderErrorUnknown = -1;

    @NotNull
    public static final String kVideoEncoderHardByteVC1 = "hardBytevc1";

    @NotNull
    public static final String kVideoEncoderHardH264 = "hardH264";
    public static final int kVideoFrameDefault = 3;

    @NotNull
    public static final String kVideoFrameDetectEncodeEnable = "enable_encode_video_detect";

    @NotNull
    public static final String kVideoFrameDetectHeight = "detect_height";

    @NotNull
    public static final String kVideoFrameDetectHistogramBinStep = "histogram_bin_step";

    @NotNull
    public static final String kVideoFrameDetectInputEnable = "enable_input_video_detect";

    @NotNull
    public static final String kVideoFrameDetectInterval = "detect_interval";

    @NotNull
    public static final String kVideoFrameDetectMaxDetectNum = "max_detect_num";

    @NotNull
    public static final String kVideoFrameDetectMaxDetectSlowTimes = "max_detect_slow_times";

    @NotNull
    public static final String kVideoFrameDetectMaxElapseMs = "max_detect_elapse_ms";

    @NotNull
    public static final String kVideoFrameDetectReportPerformance = "report_performance";

    @NotNull
    public static final String kVideoFrameDetectReportVerbose = "report_verbose";

    @NotNull
    public static final String kVideoFrameDetectThresholdUV = "uv_threshold";

    @NotNull
    public static final String kVideoFrameDetectThresholdY = "y_threshold";

    @NotNull
    public static final String kVideoFrameDetectWidth = "detect_width";

    @NotNull
    public static final String kVideoFrameDetectYuvBuffer = "enable_yuv_detect";
    public static final int kVideoFrameIDR = 1;
    public static final int kVideoFrameSPSPPS = 2;
    public static final int kVideoFrameUnknown = -1;
    public static final int kVideoHignProfile = 3;
    public static final int kVideoMainProfile = 2;
    public static final int kVideoProfileUnknown = -1;

    @NotNull
    public static final String kkeyBWProbeConfidenceParam = "upload_bw_probe_confidence_param";

    @NotNull
    public static final String kkeyBWProbeEwmaEstimate = "upload_bw_probe_ewma_estimate";

    @NotNull
    public static final String kkeyBWProbeEwmaHalfLife = "upload_bw_probe_ewma_half_life";

    @NotNull
    public static final String kkeyBWProbeEwmaWeight = "upload_bw_probe_ewma_weight";

    @NotNull
    public static final String kkeyBWProbeFilteredMaxParam = "upload_bw_probe_filtered_max_param";

    @NotNull
    public static final String kkeyBWProbeFirstOrderFilterParam = "upload_bw_probe_first_order_filter_param";

    @NotNull
    public static final String kkeyBWProbeResultStrategy = "upload_bw_probe_result_strategy";

    @NotNull
    public static final String kkeyBWProbeResultStrategyPassive = "upload_bw_probe_result_strategy_passive";

    int getInt(@Nullable String key);

    long getLong(@Nullable String key);

    void release();

    void setBool(@Nullable String key, boolean value);

    void setInt(@Nullable String key, int value);

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0003\bó\u0001\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010£\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010§\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010©\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010«\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010®\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010°\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010±\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010²\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010³\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010´\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010·\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010º\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010»\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¼\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010½\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¾\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¿\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010À\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Á\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Â\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ã\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ä\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Æ\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ç\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010È\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010É\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ê\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ë\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ì\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Í\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Î\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ï\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ð\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ñ\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ò\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ó\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ô\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Õ\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ö\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010×\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ø\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ù\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ú\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Û\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ü\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ý\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Þ\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ß\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010à\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010á\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010â\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ã\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ä\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010å\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010æ\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ç\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010è\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010é\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ê\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ë\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ì\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010í\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010î\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ï\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ð\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ñ\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ò\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ó\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ô\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010õ\u0001\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ö\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010÷\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ø\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ù\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ú\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010û\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ü\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ý\u0001\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006þ\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/live/extension/plugin/api/livepusher/ILiveWrappedTEBundle$Companion;", "", "()V", "kAudioBitWidth16Bit", "", "kAudioBitWidth8Bit", "kAudioBitWidthUnknown", "kAudioChannelMono", "kAudioChannelStereo", "kAudioChannelUnknown", "kAudioCodecAAC", "", "kAudioCodecDummy", "kAudioCodecFAAC", "kAudioCodecIESFdkAac", "kAudioCodecMediaCodecAac", "kAudioCoreFAACPLugin", "kAudioHEProfile", "kAudioHEV2Profile", "kAudioLTPProfile", "kAudioLowProfile", "kAudioMainProfile", "kAudioProfileUnknown", "kAudioSample16K", "kAudioSample32K", "kAudioSample44K", "kAudioSample8K", "kAudioSampleUnknown", "kEncoderOutputFormatAVPacket", "kEncoderOutputFormatDefault", "kKeyAecAutoSwitch", "kKeyAudioBitWidth", "kKeyAudioBitrate", "kKeyAudioCalDBSwitch", "kKeyAudioChannels", "kKeyAudioCodecType", "kKeyAudioHardware", "kKeyAudioProfileLevel", "kKeyAudioSampleHz", "kKeyAudioSamplePerChannel", "kKeyAudioVariableBitrateMode", "kKeyAudioVariableBitrateSwitch", "kKeyBWProbeAimLevel", "kKeyBWProbeBottomLevel", "kKeyBWProbeEnableHighBwOpt", "kKeyBWProbeEnableHighRttOpt", "kKeyBWProbeEnableShortProbeOpt", "kKeyBWProbeHighBwThresholdKbps", "kKeyBWProbeHighRttRatio", "kKeyBWProbeHighRttThresholdMS", "kKeyBWProbeLogInterval", "kKeyBWProbeLogIntervalMS", "kKeyBWProbeRemoveCountDown", "kKeyBWProbeRemoveCountTop", "kKeyBWProbeReportBbrInfo", "kKeyBWProbeSuggestProtocol", "kKeyBWProbeUsefulThreshCount", "kKeyBWTestTime", "kKeyBWTestTimeMS", "kKeyBottomLine540p", "kKeyBottomLine540pBwe", "kKeyBottomLine720p", "kKeyBottomLine720pBwe", "kKeyBwestBseBwStrategyParams", "kKeyByteVC1ISizeFactor", "kKeyByteVC1MosaicIssueOptimizeLevel", "kKeyByteVC1Preset", "kKeyChangeEncodeFpsThreshold", "kKeyCheckEncodeFpsInterval", "kKeyDelayStasEnable", "kKeyDropAdaptCheckInterval", "kKeyDropAdaptMaxFluFps", "kKeyEnableRtmpConnectRedirect", "kKeyEnableRtmpSendRedirect", "kKeyEncoderOutputFormat", "kKeyFixDuplicateRegisterError", "kKeyGuardTransportSetupUri", "kKeyHitNodeOptimize", "kKeyKcpParams", "kKeyLiveAuthString", "kKeyLiveIoSettings", "kKeyNetworkDetectFixDestroyIssue", "kKeyNtpServers", "kKeyOesTextureFrame", "kKeyPSNREnable", "kKeyPSNRLowerLimit", "kKeyPSNRReportFrameSpec", "kKeyPSNRReportList", "kKeyPSNRStatisticsFrames", "kKeyPSNRStatisticsPeriodSeconds", "kKeyPSNRUseByteVC0Psnr", "kKeyPSNRUseByteVC1Psnr", "kKeyPacketSendValidTimeHybridThreshMS", "kKeyPacketSendValidTimeMS", "kKeyPacketSendValidTimeProberThreshMS", "kKeyPrePushStreamBitrate", "kKeyPrePushStreamDropFrameRange", "kKeyPrePushStreamFps", "kKeyPrePushStreamThreshold", "kKeyQosId", "kKeyQuicParams", "kKeyRTMPAudioBitrate", "kKeyRTMPBwEstStrategy", "kKeyRTMPINITVideoBitrate", "kKeyRTMPMAXVideoBitrate", "kKeyRTMPMINVideoBitrate", "kKeyRTMPTcUrl", "kKeyRcBitrateEnablePsnr", "kKeyRcBitrateEntrance", "kKeyRealUrl", "kKeyRtmNetBadInterval", "kKeyRtmNetBadLos", "kKeyRtmNetBadRtt", "kKeyRtmNetPoorInterval", "kKeyRtmNetPoorLos", "kKeyRtmNetPoorRtt", "kKeyRtmNetReport", "kKeyRtmSendPacketProtect", "kKeyRtmStatInterval", "kKeyRtmpCacheCfgParams", "kKeyRtsBweThreshhold", "kKeyRtsConfig", "kKeyRtsEnalbeDtls", "kKeyRtsEngineConfig", "kKeyRtsHttpPort", "kKeyRtsHttpTimeout", "kKeyRtsPushQuery", "kKeySITIEnable", "kKeySeiNtpTimeShift", "kKeySessionId", "kKeyTransportEnableNewUpdateSendCacheConfig", "kKeyTransportProtocol", "kKeyVfrSupportedRatio", "kKeyVideoAdapterCropH", "kKeyVideoAdapterCropMode", "kKeyVideoAdapterCropW", "kKeyVideoAdapterCropX", "kKeyVideoAdapterCropY", "kKeyVideoAdapterDisableDropFrame", "kKeyVideoAdapterEnableDropAdapt", "kKeyVideoAdapterEnableSmooth", "kKeyVideoAdapterExtFps", "kKeyVideoAdapterUsingAdaptedXY", "kKeyVideoBFrameBitrateRatio", "kKeyVideoBitrate", "kKeyVideoBitrateAdjustFreq", "kKeyVideoBitrateRatio", "kKeyVideoCAECategory", "kKeyVideoCaptureFps", "kKeyVideoCodecType", "kKeyVideoConfigurationType", "kKeyVideoConstantTimePeriodGop", "kKeyVideoEnableBFrame", "kKeyVideoEnableHardEncBFrame", "kKeyVideoEnableNtp", "kKeyVideoEnableSeiCallback", "kKeyVideoEncodeMaxSubLayersMinus1", "kKeyVideoEncodePerfPrior", "kKeyVideoEncoderGetFrameQP", "kKeyVideoEncoderOesResetThread", "kKeyVideoEncoderStrategy", "kKeyVideoFixHWEncDts", "kKeyVideoFps", "kKeyVideoFpsParamForEncode", "kKeyVideoFrameDetectColorRatioUV", "kKeyVideoFrameDetectColorRatioY", "kKeyVideoFrameDetectReportDetectCount", "kKeyVideoFrameRateMode", "kKeyVideoGOP", "kKeyVideoHardEncBitrateMode", "kKeyVideoHardware", "kKeyVideoHeight", "kKeyVideoIsYuvFrame", "kKeyVideoLossless", "kKeyVideoMarkLayeredBFrame", "kKeyVideoMaxBitrate", "kKeyVideoMaxTimePeriodGopSec", "kKeyVideoMinBitrate", "kKeyVideoNoDropFrame", "kKeyVideoProfileLevel", "kKeyVideoQPRangeSwitch", "kKeyVideoQPSettings", "kKeyVideoROIAssetDir", "kKeyVideoROIBitrateRatio", "kKeyVideoROIOn", "kKeyVideoROIQP", "kKeyVideoROISettings", "kKeyVideoROIStretch", "kKeyVideoSoftwareEncoderBitRateRatioMaxtoDefault", "kKeyVideoSoftwareEncoderBitRateRatioMintoDefault", "kKeyVideoSoftwareEncoderMinMaxBitrateAdjust", "kKeyVideoWidth", "kNetworkDetectEnable", "kNetworkDetectEnableIPv6", "kNetworkDetectEnablePingTarget", "kNetworkDetectFirstTTL", "kNetworkDetectMaxIntervalMs", "kNetworkDetectMaxTTL", "kNetworkDetectMinIntervalMs", "kNetworkDetectPingProbeCount", "kNetworkDetectProbesPerHop", "kNetworkDetectProbesTimeoutMs", "kRtmpTcpCork", "kValueVideoInvalidQP", "kValueVideoROIOn", "kVideoBaselineProfile", "kVideoByteVC1HighProfile", "kVideoByteVC1MainProfile", "kVideoCodecByteVC0", "kVideoCodecByteVC1", "kVideoCodecByteVC1Plugin", "kVideoCodecDummy", "kVideoCodecH264", "kVideoCodecH264Plugin", "kVideoCodecIESX264", "kVideoCodecOpenH264", "kVideoEncodeBitrateModeCBR", "kVideoEncodeBitrateModeCQ", "kVideoEncodeBitrateModeVBR", "kVideoEncoderByteVC0", "kVideoEncoderByteVC1", "kVideoEncoderEncodeFailed", "kVideoEncoderErrorUnknown", "kVideoEncoderHardByteVC1", "kVideoEncoderHardH264", "kVideoFrameDefault", "kVideoFrameDetectEncodeEnable", "kVideoFrameDetectHeight", "kVideoFrameDetectHistogramBinStep", "kVideoFrameDetectInputEnable", "kVideoFrameDetectInterval", "kVideoFrameDetectMaxDetectNum", "kVideoFrameDetectMaxDetectSlowTimes", "kVideoFrameDetectMaxElapseMs", "kVideoFrameDetectReportPerformance", "kVideoFrameDetectReportVerbose", "kVideoFrameDetectThresholdUV", "kVideoFrameDetectThresholdY", "kVideoFrameDetectWidth", "kVideoFrameDetectYuvBuffer", "kVideoFrameIDR", "kVideoFrameSPSPPS", "kVideoFrameUnknown", "kVideoHignProfile", "kVideoMainProfile", "kVideoProfileUnknown", "kkeyBWProbeConfidenceParam", "kkeyBWProbeEwmaEstimate", "kkeyBWProbeEwmaHalfLife", "kkeyBWProbeEwmaWeight", "kkeyBWProbeFilteredMaxParam", "kkeyBWProbeFirstOrderFilterParam", "kkeyBWProbeResultStrategy", "kkeyBWProbeResultStrategyPassive", "live_extension_plugin_api_saasRelease"}, k = 1, mv = {1, 4, 3})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int kAudioBitWidth16Bit = 16;
        public static final int kAudioBitWidth8Bit = 8;
        public static final int kAudioBitWidthUnknown = 0;
        public static final int kAudioChannelMono = 1;
        public static final int kAudioChannelStereo = 2;
        public static final int kAudioChannelUnknown = 0;

        @NotNull
        public static final String kAudioCodecAAC = "audio/aac";

        @NotNull
        public static final String kAudioCodecDummy = "audio/dummy";

        @NotNull
        public static final String kAudioCodecFAAC = "audio/faac";

        @NotNull
        public static final String kAudioCodecIESFdkAac = "audio/IESfdk-aac";

        @NotNull
        public static final String kAudioCodecMediaCodecAac = "audio/mp4a-latm";

        @NotNull
        public static final String kAudioCoreFAACPLugin = "audio/fdkaac-plugin";
        public static final int kAudioHEProfile = 3;
        public static final int kAudioHEV2Profile = 4;
        public static final int kAudioLTPProfile = 2;
        public static final int kAudioLowProfile = 1;
        public static final int kAudioMainProfile = 0;
        public static final int kAudioProfileUnknown = -1;
        public static final int kAudioSample16K = 16000;
        public static final int kAudioSample32K = 32000;
        public static final int kAudioSample44K = 44100;
        public static final int kAudioSample8K = 8000;
        public static final int kAudioSampleUnknown = 0;
        public static final int kEncoderOutputFormatAVPacket = 1;
        public static final int kEncoderOutputFormatDefault = 0;

        @NotNull
        public static final String kKeyAecAutoSwitch = "audio_aec_auto_switch";

        @NotNull
        public static final String kKeyAudioBitWidth = "audio_bit_width";

        @NotNull
        public static final String kKeyAudioBitrate = "audio_bit_rate";

        @NotNull
        public static final String kKeyAudioCalDBSwitch = "audio_db_cal_switch";

        @NotNull
        public static final String kKeyAudioChannels = "audio_channels";

        @NotNull
        public static final String kKeyAudioCodecType = "audio_type";

        @NotNull
        public static final String kKeyAudioHardware = "audio_enable_accelera";

        @NotNull
        public static final String kKeyAudioProfileLevel = "audio_profileLevel";

        @NotNull
        public static final String kKeyAudioSampleHz = "audio_sample";

        @NotNull
        public static final String kKeyAudioSamplePerChannel = "audio_sample_per_Channel";

        @NotNull
        public static final String kKeyAudioVariableBitrateMode = "audio_variable_bitrate_mode";

        @NotNull
        public static final String kKeyAudioVariableBitrateSwitch = "audio_variable_bitrate_switch";

        @NotNull
        public static final String kKeyBWProbeAimLevel = "upload_bw_probe_aim_level";

        @NotNull
        public static final String kKeyBWProbeBottomLevel = "upload_bw_probe_bottom_level";

        @NotNull
        public static final String kKeyBWProbeEnableHighBwOpt = "upload_bw_probe_enable_high_bw_opt";

        @NotNull
        public static final String kKeyBWProbeEnableHighRttOpt = "upload_bw_probe_enable_high_rtt_opt";

        @NotNull
        public static final String kKeyBWProbeEnableShortProbeOpt = "upload_bw_probe_enable_short_probe_opt";

        @NotNull
        public static final String kKeyBWProbeHighBwThresholdKbps = "upload_bw_probe_high_bw_threshold_kbps";

        @NotNull
        public static final String kKeyBWProbeHighRttRatio = "upload_bw_probe_high_rtt_ratio";

        @NotNull
        public static final String kKeyBWProbeHighRttThresholdMS = "upload_bw_probe_high_rtt_threshold_ms";

        @NotNull
        public static final String kKeyBWProbeLogInterval = "upload_bw_probe_log_interval";

        @NotNull
        public static final String kKeyBWProbeLogIntervalMS = "upload_bw_probe_log_interval_ms";

        @NotNull
        public static final String kKeyBWProbeRemoveCountDown = "upload_bw_probe_remove_count_down";

        @NotNull
        public static final String kKeyBWProbeRemoveCountTop = "upload_bw_probe_remove_count_top";

        @NotNull
        public static final String kKeyBWProbeReportBbrInfo = "upload_bw_probe_report_bbr_info";

        @NotNull
        public static final String kKeyBWProbeSuggestProtocol = "upload_bw_probe_suggest_protocol";

        @NotNull
        public static final String kKeyBWProbeUsefulThreshCount = "upload_bw_probe_useful_sample_count";

        @NotNull
        public static final String kKeyBWTestTime = "upload_bw_test_time";

        @NotNull
        public static final String kKeyBWTestTimeMS = "upload_bw_test_time_ms";

        @NotNull
        public static final String kKeyBottomLine540p = "bottom_line_540p";

        @NotNull
        public static final String kKeyBottomLine540pBwe = "bottom_line_540p_bwe";

        @NotNull
        public static final String kKeyBottomLine720p = "bottom_line_720p";

        @NotNull
        public static final String kKeyBottomLine720pBwe = "bottom_line_720p_bwe";

        @NotNull
        public static final String kKeyBwestBseBwStrategyParams = "bwestBaseBwStrategy_params";

        @NotNull
        public static final String kKeyByteVC1ISizeFactor = "bytevc1_i_size_factor";

        @NotNull
        public static final String kKeyByteVC1MosaicIssueOptimizeLevel = "bytevc1_mosaic_issue_optimize_level";

        @NotNull
        public static final String kKeyByteVC1Preset = "bytevc1_preset";

        @NotNull
        public static final String kKeyChangeEncodeFpsThreshold = "change_encode_fps_threshold";

        @NotNull
        public static final String kKeyCheckEncodeFpsInterval = "check_encode_fps_interval";

        @NotNull
        public static final String kKeyDelayStasEnable = "estream_transport_delay_enable";

        @NotNull
        public static final String kKeyDropAdaptCheckInterval = "video_adapter_drop_adapt_check_interval";

        @NotNull
        public static final String kKeyDropAdaptMaxFluFps = "video_adapter_drop_adapt_max_flu_fps";

        @NotNull
        public static final String kKeyEnableRtmpConnectRedirect = "enable_rtmp_connect_redirect";

        @NotNull
        public static final String kKeyEnableRtmpSendRedirect = "enable_rtmp_send_redirect";

        @NotNull
        public static final String kKeyEncoderOutputFormat = "encoder_output_fmt";

        @NotNull
        public static final String kKeyFixDuplicateRegisterError = "FixDuplicateRegisterError";

        @NotNull
        public static final String kKeyGuardTransportSetupUri = "rtmp_guard_setup_uri";

        @NotNull
        public static final String kKeyHitNodeOptimize = "hit_node_optimize";

        @NotNull
        public static final String kKeyKcpParams = "kcp_params";

        @NotNull
        public static final String kKeyLiveAuthString = "live_auth_string";

        @NotNull
        public static final String kKeyLiveIoSettings = "liveio_settings";

        @NotNull
        public static final String kKeyNetworkDetectFixDestroyIssue = "fix_destroy_issue";

        @NotNull
        public static final String kKeyNtpServers = "ntp_servers";

        @NotNull
        public static final String kKeyOesTextureFrame = "oes_texture_frame";

        @NotNull
        public static final String kKeyPSNREnable = "estream_psnr_enable";

        @NotNull
        public static final String kKeyPSNRLowerLimit = "psnr_lower_limit";

        @NotNull
        public static final String kKeyPSNRReportFrameSpec = "psnr_report_frame_spec";

        @NotNull
        public static final String kKeyPSNRReportList = "psnr_report_list";

        @NotNull
        public static final String kKeyPSNRStatisticsFrames = "psnr_statistic_frames";

        @NotNull
        public static final String kKeyPSNRStatisticsPeriodSeconds = "psnr_statistic_period_seconds";

        @NotNull
        public static final String kKeyPSNRUseByteVC0Psnr = "psnr_use_bytevc0_psnr";

        @NotNull
        public static final String kKeyPSNRUseByteVC1Psnr = "psnr_use_bytevc1_psnr";

        @NotNull
        public static final String kKeyPacketSendValidTimeHybridThreshMS = "packet_send_valid_time_hybrid_thresh_ms";

        @NotNull
        public static final String kKeyPacketSendValidTimeMS = "packet_send_valid_time_ms";

        @NotNull
        public static final String kKeyPacketSendValidTimeProberThreshMS = "packet_send_valid_time_prober_thresh_ms";

        @NotNull
        public static final String kKeyPrePushStreamBitrate = "pre_push_stream_bitrate";

        @NotNull
        public static final String kKeyPrePushStreamDropFrameRange = "pre_push_stream_drop_frame_range";

        @NotNull
        public static final String kKeyPrePushStreamFps = "pre_push_stream_fps";

        @NotNull
        public static final String kKeyPrePushStreamThreshold = "pre_push_stream_threshold";

        @NotNull
        public static final String kKeyQosId = "qos_id";

        @NotNull
        public static final String kKeyQuicParams = "quic_params";

        @NotNull
        public static final String kKeyRTMPAudioBitrate = "rtmp_init_audio_bitrate";

        @NotNull
        public static final String kKeyRTMPBwEstStrategy = "rtmp_bw_est_strategy";

        @NotNull
        public static final String kKeyRTMPINITVideoBitrate = "rtmp_init_video_bitrate";

        @NotNull
        public static final String kKeyRTMPMAXVideoBitrate = "rtmp_max_video_bitrate";

        @NotNull
        public static final String kKeyRTMPMINVideoBitrate = "rtmp_min_video_bitrate";

        @NotNull
        public static final String kKeyRTMPTcUrl = "rtmp_tc_url";

        @NotNull
        public static final String kKeyRcBitrateEnablePsnr = "rc_bitrate_enable_psnr";

        @NotNull
        public static final String kKeyRcBitrateEntrance = "rc_bitrate_entrance";

        @NotNull
        public static final String kKeyRealUrl = "real_url";

        @NotNull
        public static final String kKeyRtmNetBadInterval = "rtm_network_bad_interval";

        @NotNull
        public static final String kKeyRtmNetBadLos = "rtm_network_bad_los";

        @NotNull
        public static final String kKeyRtmNetBadRtt = "rtm_network_bad_rtt";

        @NotNull
        public static final String kKeyRtmNetPoorInterval = "rtm_network_poor_interval";

        @NotNull
        public static final String kKeyRtmNetPoorLos = "rtm_network_poor_los";

        @NotNull
        public static final String kKeyRtmNetPoorRtt = "rtm_network_poor_rtt";

        @NotNull
        public static final String kKeyRtmNetReport = "rtm_network_report_enable";

        @NotNull
        public static final String kKeyRtmSendPacketProtect = "rtm_send_packet_protect";

        @NotNull
        public static final String kKeyRtmStatInterval = "rtm_stat_interval";

        @NotNull
        public static final String kKeyRtmpCacheCfgParams = "rtmp_cache_cfg";

        @NotNull
        public static final String kKeyRtsBweThreshhold = "rts_bwe_threshhold";

        @NotNull
        public static final String kKeyRtsConfig = "rts_config";

        @NotNull
        public static final String kKeyRtsEnalbeDtls = "rts_enable_dtls";

        @NotNull
        public static final String kKeyRtsEngineConfig = "rts_engine_cfg";

        @NotNull
        public static final String kKeyRtsHttpPort = "rts_http_port";

        @NotNull
        public static final String kKeyRtsHttpTimeout = "rts_http_timeout";

        @NotNull
        public static final String kKeyRtsPushQuery = "rts_push_query";

        @NotNull
        public static final String kKeySITIEnable = "estream_siti_enable";

        @NotNull
        public static final String kKeySeiNtpTimeShift = "sei_ntp_time_shift";

        @NotNull
        public static final String kKeySessionId = "session_id";

        @NotNull
        public static final String kKeyTransportEnableNewUpdateSendCacheConfig = "transport_enable_new_update_send_cache_config";

        @NotNull
        public static final String kKeyTransportProtocol = "push_protocol";

        @NotNull
        public static final String kKeyVfrSupportedRatio = "vfr_supported_ratio";

        @NotNull
        public static final String kKeyVideoAdapterCropH = "video_adapter_crop_h";

        @NotNull
        public static final String kKeyVideoAdapterCropMode = "video_adapter_crop_mode";

        @NotNull
        public static final String kKeyVideoAdapterCropW = "video_adapter_crop_w";

        @NotNull
        public static final String kKeyVideoAdapterCropX = "video_adapter_crop_x";

        @NotNull
        public static final String kKeyVideoAdapterCropY = "video_adapter_crop_y";

        @NotNull
        public static final String kKeyVideoAdapterDisableDropFrame = "video_adapter_disable_drop_frame";

        @NotNull
        public static final String kKeyVideoAdapterEnableDropAdapt = "video_adapter_enable_drop_adapt";

        @NotNull
        public static final String kKeyVideoAdapterEnableSmooth = "video_adapter_enable_smooth";

        @NotNull
        public static final String kKeyVideoAdapterExtFps = "video_adapter_ext_fps";

        @NotNull
        public static final String kKeyVideoAdapterUsingAdaptedXY = "video_adapter_using_adapted_xy";

        @NotNull
        public static final String kKeyVideoBFrameBitrateRatio = "bFrameBitrateRatio";

        @NotNull
        public static final String kKeyVideoBitrate = "video_bitrate";

        @NotNull
        public static final String kKeyVideoBitrateAdjustFreq = "bitrate_adjust_freq";

        @NotNull
        public static final String kKeyVideoBitrateRatio = "bitrateRatio";

        @NotNull
        public static final String kKeyVideoCAECategory = "video_cae_category";

        @NotNull
        public static final String kKeyVideoCaptureFps = "video_cap_fps";

        @NotNull
        public static final String kKeyVideoCodecType = "video_type";

        @NotNull
        public static final String kKeyVideoConfigurationType = "configuration_type";

        @NotNull
        public static final String kKeyVideoConstantTimePeriodGop = "video_const_time_period_gop";

        @NotNull
        public static final String kKeyVideoEnableBFrame = "enableBFrame";

        @NotNull
        public static final String kKeyVideoEnableHardEncBFrame = "video_enable_hard_enc_bframe";

        @NotNull
        public static final String kKeyVideoEnableNtp = "video_enable_ntp";

        @NotNull
        public static final String kKeyVideoEnableSeiCallback = "video_enable_sei_callback";

        @NotNull
        public static final String kKeyVideoEncodeMaxSubLayersMinus1 = "max_sub_layers_minus1";

        @NotNull
        public static final String kKeyVideoEncodePerfPrior = "video_encode_perf_prior";

        @NotNull
        public static final String kKeyVideoEncoderGetFrameQP = "video_encoder_get_frame_qp";

        @NotNull
        public static final String kKeyVideoEncoderOesResetThread = "video_encoder_oes_reset_thread";

        @NotNull
        public static final String kKeyVideoEncoderStrategy = "videoEncoderStrategy";

        @NotNull
        public static final String kKeyVideoFixHWEncDts = "video_fix_hardware_enc_dts";

        @NotNull
        public static final String kKeyVideoFps = "video_fps";

        @NotNull
        public static final String kKeyVideoFpsParamForEncode = "video_fps_param_for_encode";

        @NotNull
        public static final String kKeyVideoFrameDetectColorRatioUV = "uv_color_ratio";

        @NotNull
        public static final String kKeyVideoFrameDetectColorRatioY = "y_color_ratio";

        @NotNull
        public static final String kKeyVideoFrameDetectReportDetectCount = "report_detect_count";

        @NotNull
        public static final String kKeyVideoFrameRateMode = "frame_rate_mode";

        @NotNull
        public static final String kKeyVideoGOP = "video_gop";

        @NotNull
        public static final String kKeyVideoHardEncBitrateMode = "video_hard_enc_bitrate_mode";

        @NotNull
        public static final String kKeyVideoHardware = "video_enable_accelera";

        @NotNull
        public static final String kKeyVideoHeight = "video_height";

        @NotNull
        public static final String kKeyVideoIsYuvFrame = "video_is_yuv_frame";

        @NotNull
        public static final String kKeyVideoLossless = "video_lossless_encode";

        @NotNull
        public static final String kKeyVideoMarkLayeredBFrame = "video_mark_layered_bframe";

        @NotNull
        public static final String kKeyVideoMaxBitrate = "video_max_bitrate";

        @NotNull
        public static final String kKeyVideoMaxTimePeriodGopSec = "video_gop_sec_max";

        @NotNull
        public static final String kKeyVideoMinBitrate = "video_min_bitrate";

        @NotNull
        public static final String kKeyVideoNoDropFrame = "video_no_drop_frame";

        @NotNull
        public static final String kKeyVideoProfileLevel = "video_profileLevel";

        @NotNull
        public static final String kKeyVideoQPRangeSwitch = "enable_video_qp_range";

        @NotNull
        public static final String kKeyVideoQPSettings = "video_qp_settings";

        @NotNull
        public static final String kKeyVideoROIAssetDir = "roi_asset_dir";

        @NotNull
        public static final String kKeyVideoROIBitrateRatio = "roi_bitrate_ratio";

        @NotNull
        public static final String kKeyVideoROIOn = "roi_on";

        @NotNull
        public static final String kKeyVideoROIQP = "roi_qp";

        @NotNull
        public static final String kKeyVideoROISettings = "roi_settings";

        @NotNull
        public static final String kKeyVideoROIStretch = "roi_stretch";

        @NotNull
        public static final String kKeyVideoSoftwareEncoderBitRateRatioMaxtoDefault = "software_encoder_bitrate_ratio_max_to_default";

        @NotNull
        public static final String kKeyVideoSoftwareEncoderBitRateRatioMintoDefault = "software_encoder_bitrate_ratio_min_to_default";

        @NotNull
        public static final String kKeyVideoSoftwareEncoderMinMaxBitrateAdjust = "software_encoder_min_max_bitrate_adjust";

        @NotNull
        public static final String kKeyVideoWidth = "video_width";

        @NotNull
        public static final String kNetworkDetectEnable = "enable_network_detect";

        @NotNull
        public static final String kNetworkDetectEnableIPv6 = "enable_ipv6";

        @NotNull
        public static final String kNetworkDetectEnablePingTarget = "enable_ping_target";

        @NotNull
        public static final String kNetworkDetectFirstTTL = "first_ttl";

        @NotNull
        public static final String kNetworkDetectMaxIntervalMs = "max_detect_interval";

        @NotNull
        public static final String kNetworkDetectMaxTTL = "max_ttl";

        @NotNull
        public static final String kNetworkDetectMinIntervalMs = "min_detect_interval";

        @NotNull
        public static final String kNetworkDetectPingProbeCount = "ping_probe_count";

        @NotNull
        public static final String kNetworkDetectProbesPerHop = "probes_per_hop";

        @NotNull
        public static final String kNetworkDetectProbesTimeoutMs = "probe_timeout_ms";

        @NotNull
        public static final String kRtmpTcpCork = "rtmp_tcp_cork";
        public static final int kValueVideoInvalidQP = -100;
        public static final int kValueVideoROIOn = 1;
        public static final int kVideoBaselineProfile = 1;
        public static final int kVideoByteVC1HighProfile = 5;
        public static final int kVideoByteVC1MainProfile = 4;

        @NotNull
        public static final String kVideoCodecByteVC0 = "video/bytevc0";

        @NotNull
        public static final String kVideoCodecByteVC1 = "video/bytevc1";

        @NotNull
        public static final String kVideoCodecByteVC1Plugin = "video/plugin_bytevc1";

        @NotNull
        public static final String kVideoCodecDummy = "video/dummy";

        @NotNull
        public static final String kVideoCodecH264 = "video/avc";

        @NotNull
        public static final String kVideoCodecH264Plugin = "video/plugin_avc";

        @NotNull
        public static final String kVideoCodecIESX264 = "video/IESx264";

        @NotNull
        public static final String kVideoCodecOpenH264 = "video/svc";
        public static final int kVideoEncodeBitrateModeCBR = 2;
        public static final int kVideoEncodeBitrateModeCQ = 0;
        public static final int kVideoEncodeBitrateModeVBR = 1;

        @NotNull
        public static final String kVideoEncoderByteVC0 = "bytevc0";

        @NotNull
        public static final String kVideoEncoderByteVC1 = "bytevc1";
        public static final int kVideoEncoderEncodeFailed = -2;
        public static final int kVideoEncoderErrorUnknown = -1;

        @NotNull
        public static final String kVideoEncoderHardByteVC1 = "hardBytevc1";

        @NotNull
        public static final String kVideoEncoderHardH264 = "hardH264";
        public static final int kVideoFrameDefault = 3;

        @NotNull
        public static final String kVideoFrameDetectEncodeEnable = "enable_encode_video_detect";

        @NotNull
        public static final String kVideoFrameDetectHeight = "detect_height";

        @NotNull
        public static final String kVideoFrameDetectHistogramBinStep = "histogram_bin_step";

        @NotNull
        public static final String kVideoFrameDetectInputEnable = "enable_input_video_detect";

        @NotNull
        public static final String kVideoFrameDetectInterval = "detect_interval";

        @NotNull
        public static final String kVideoFrameDetectMaxDetectNum = "max_detect_num";

        @NotNull
        public static final String kVideoFrameDetectMaxDetectSlowTimes = "max_detect_slow_times";

        @NotNull
        public static final String kVideoFrameDetectMaxElapseMs = "max_detect_elapse_ms";

        @NotNull
        public static final String kVideoFrameDetectReportPerformance = "report_performance";

        @NotNull
        public static final String kVideoFrameDetectReportVerbose = "report_verbose";

        @NotNull
        public static final String kVideoFrameDetectThresholdUV = "uv_threshold";

        @NotNull
        public static final String kVideoFrameDetectThresholdY = "y_threshold";

        @NotNull
        public static final String kVideoFrameDetectWidth = "detect_width";

        @NotNull
        public static final String kVideoFrameDetectYuvBuffer = "enable_yuv_detect";
        public static final int kVideoFrameIDR = 1;
        public static final int kVideoFrameSPSPPS = 2;
        public static final int kVideoFrameUnknown = -1;
        public static final int kVideoHignProfile = 3;
        public static final int kVideoMainProfile = 2;
        public static final int kVideoProfileUnknown = -1;

        @NotNull
        public static final String kkeyBWProbeConfidenceParam = "upload_bw_probe_confidence_param";

        @NotNull
        public static final String kkeyBWProbeEwmaEstimate = "upload_bw_probe_ewma_estimate";

        @NotNull
        public static final String kkeyBWProbeEwmaHalfLife = "upload_bw_probe_ewma_half_life";

        @NotNull
        public static final String kkeyBWProbeEwmaWeight = "upload_bw_probe_ewma_weight";

        @NotNull
        public static final String kkeyBWProbeFilteredMaxParam = "upload_bw_probe_filtered_max_param";

        @NotNull
        public static final String kkeyBWProbeFirstOrderFilterParam = "upload_bw_probe_first_order_filter_param";

        @NotNull
        public static final String kkeyBWProbeResultStrategy = "upload_bw_probe_result_strategy";

        @NotNull
        public static final String kkeyBWProbeResultStrategyPassive = "upload_bw_probe_result_strategy_passive";

        private Companion() {
        }
    }
}
