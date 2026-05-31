package com.win11.desktop.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.emulatorDataStore: DataStore<Preferences> by preferencesDataStore(name = "emulator_settings")

class EmulatorSettings(private val context: Context) {

    private object K {
        val emulatorName = stringPreferencesKey("emulator_name")
        val autoCheckUpdate = booleanPreferencesKey("auto_check_update")
        val allowBackgroundRun = booleanPreferencesKey("allow_background_run")
        val startFullscreen = booleanPreferencesKey("start_fullscreen")
        val systemLanguage = intPreferencesKey("system_language")
        val logLevel = intPreferencesKey("log_level")
        val autoSendCrashReport = booleanPreferencesKey("auto_send_crash_report")
        val resolution = intPreferencesKey("resolution")
        val customWidth = intPreferencesKey("custom_width")
        val customHeight = intPreferencesKey("custom_height")
        val dpi = intPreferencesKey("dpi")
        val renderEngine = intPreferencesKey("render_engine")
        val frameRateLimit = intPreferencesKey("frame_rate_limit")
        val windowMode = intPreferencesKey("window_mode")
        val autoScaleHighDpi = booleanPreferencesKey("auto_scale_high_dpi")
        val showTouchPosition = booleanPreferencesKey("show_touch_position")
        val screenCornerRadius = intPreferencesKey("screen_corner_radius")
        val cpuCores = intPreferencesKey("cpu_cores")
        val memorySize = intPreferencesKey("memory_size")
        val diskCacheSize = intPreferencesKey("disk_cache_size")
        val enableVTAcceleration = booleanPreferencesKey("enable_vt_acceleration")
        val enableBridgeNetwork = booleanPreferencesKey("enable_bridge_network")
        val diskWriteMode = intPreferencesKey("disk_write_mode")
        val limitCpuOnBackground = booleanPreferencesKey("limit_cpu_on_background")
        val fastBoot = booleanPreferencesKey("fast_boot")
        val sharedFolders = stringPreferencesKey("shared_folders")
        val sharedFolderReadOnly = booleanPreferencesKey("shared_folder_read_only")
        val clipboardMode = intPreferencesKey("clipboard_mode")
        val dragDropAction = intPreferencesKey("drag_drop_action")
        val internalStorageUsed = stringPreferencesKey("internal_storage_used")
        val sdCardEnabled = booleanPreferencesKey("sd_card_enabled")
        val sdCardSize = intPreferencesKey("sd_card_size")
        val networkMode = intPreferencesKey("network_mode")
        val dnsServer = stringPreferencesKey("dns_server")
        val simulateNetwork = booleanPreferencesKey("simulate_network")
        val networkLatency = intPreferencesKey("network_latency")
        val packetLossRate = intPreferencesKey("packet_loss_rate")
        val simulateGps = booleanPreferencesKey("simulate_gps")
        val gpsLatitude = doublePreferencesKey("gps_latitude")
        val gpsLongitude = doublePreferencesKey("gps_longitude")
        val enableProxy = booleanPreferencesKey("enable_proxy")
        val proxyAddress = stringPreferencesKey("proxy_address")
        val proxyPort = stringPreferencesKey("proxy_port")
        val randomizeMacOnBoot = booleanPreferencesKey("randomize_mac_on_boot")
        val usbNetworkSharing = booleanPreferencesKey("usb_network_sharing")
        val enableKeyMapping = booleanPreferencesKey("enable_key_mapping")
        val keyMappingProfile = intPreferencesKey("key_mapping_profile")
        val useRawMouseInput = booleanPreferencesKey("use_raw_mouse_input")
        val touchSimMode = intPreferencesKey("touch_sim_mode")
        val gamepadSupport = booleanPreferencesKey("gamepad_support")
        val reverseScroll = booleanPreferencesKey("reverse_scroll")
        val enableAudio = booleanPreferencesKey("enable_audio")
        val outputDevice = intPreferencesKey("output_device")
        val volume = intPreferencesKey("volume")
        val enableMicrophone = booleanPreferencesKey("enable_microphone")
        val micDevice = intPreferencesKey("mic_device")
        val micGain = intPreferencesKey("mic_gain")
        val audioLatencyMode = intPreferencesKey("audio_latency_mode")
        val shortcutToggleWindow = stringPreferencesKey("shortcut_toggle_window")
        val shortcutFullscreen = stringPreferencesKey("shortcut_fullscreen")
        val shortcutRotate = stringPreferencesKey("shortcut_rotate")
        val shortcutScreenshot = stringPreferencesKey("shortcut_screenshot")
        val shortcutVolumeUp = stringPreferencesKey("shortcut_volume_up")
        val shortcutVolumeDown = stringPreferencesKey("shortcut_volume_down")
        val shortcutHome = stringPreferencesKey("shortcut_home")
        val shortcutBack = stringPreferencesKey("shortcut_back")
        val shortcutRecentApps = stringPreferencesKey("shortcut_recent_apps")
        val updateChannel = intPreferencesKey("update_channel")
        val autoDownloadUpdate = booleanPreferencesKey("auto_download_update")
        val themeMode = intPreferencesKey("theme_mode")
        val accentColor = intPreferencesKey("accent_color")
    }

    val emulatorName: Flow<String> = context.emulatorDataStore.data.map { it[K.emulatorName] ?: "Android Emulator" }
    val autoCheckUpdate: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.autoCheckUpdate] ?: true }
    val allowBackgroundRun: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.allowBackgroundRun] ?: false }
    val startFullscreen: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.startFullscreen] ?: false }
    val systemLanguage: Flow<Int> = context.emulatorDataStore.data.map { it[K.systemLanguage] ?: 0 }
    val logLevel: Flow<Int> = context.emulatorDataStore.data.map { it[K.logLevel] ?: 2 }
    val autoSendCrashReport: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.autoSendCrashReport] ?: false }

    val resolution: Flow<Int> = context.emulatorDataStore.data.map { it[K.resolution] ?: 2 }
    val customWidth: Flow<Int> = context.emulatorDataStore.data.map { it[K.customWidth] ?: 1280 }
    val customHeight: Flow<Int> = context.emulatorDataStore.data.map { it[K.customHeight] ?: 720 }
    val dpi: Flow<Int> = context.emulatorDataStore.data.map { it[K.dpi] ?: 320 }
    val renderEngine: Flow<Int> = context.emulatorDataStore.data.map { it[K.renderEngine] ?: 1 }
    val frameRateLimit: Flow<Int> = context.emulatorDataStore.data.map { it[K.frameRateLimit] ?: 1 }
    val windowMode: Flow<Int> = context.emulatorDataStore.data.map { it[K.windowMode] ?: 0 }
    val autoScaleHighDpi: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.autoScaleHighDpi] ?: true }
    val showTouchPosition: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.showTouchPosition] ?: false }
    val screenCornerRadius: Flow<Int> = context.emulatorDataStore.data.map { it[K.screenCornerRadius] ?: 0 }

    val cpuCores: Flow<Int> = context.emulatorDataStore.data.map { it[K.cpuCores] ?: 4 }
    val memorySize: Flow<Int> = context.emulatorDataStore.data.map { it[K.memorySize] ?: 4 }
    val diskCacheSize: Flow<Int> = context.emulatorDataStore.data.map { it[K.diskCacheSize] ?: 2048 }
    val enableVTAcceleration: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.enableVTAcceleration] ?: true }
    val enableBridgeNetwork: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.enableBridgeNetwork] ?: false }
    val diskWriteMode: Flow<Int> = context.emulatorDataStore.data.map { it[K.diskWriteMode] ?: 0 }
    val limitCpuOnBackground: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.limitCpuOnBackground] ?: true }
    val fastBoot: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.fastBoot] ?: true }

    val sharedFolders: Flow<String> = context.emulatorDataStore.data.map { it[K.sharedFolders] ?: "[]" }
    val sharedFolderReadOnly: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.sharedFolderReadOnly] ?: false }
    val clipboardMode: Flow<Int> = context.emulatorDataStore.data.map { it[K.clipboardMode] ?: 2 }
    val dragDropAction: Flow<Int> = context.emulatorDataStore.data.map { it[K.dragDropAction] ?: 2 }
    val internalStorageUsed: Flow<String> = context.emulatorDataStore.data.map { it[K.internalStorageUsed] ?: "2.4 GB / 8 GB" }
    val sdCardEnabled: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.sdCardEnabled] ?: false }
    val sdCardSize: Flow<Int> = context.emulatorDataStore.data.map { it[K.sdCardSize] ?: 2048 }

    val networkMode: Flow<Int> = context.emulatorDataStore.data.map { it[K.networkMode] ?: 0 }
    val dnsServer: Flow<String> = context.emulatorDataStore.data.map { it[K.dnsServer] ?: "自动获取" }
    val simulateNetwork: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.simulateNetwork] ?: false }
    val networkLatency: Flow<Int> = context.emulatorDataStore.data.map { it[K.networkLatency] ?: 0 }
    val packetLossRate: Flow<Int> = context.emulatorDataStore.data.map { it[K.packetLossRate] ?: 0 }
    val simulateGps: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.simulateGps] ?: false }
    val gpsLatitude: Flow<Double> = context.emulatorDataStore.data.map { it[K.gpsLatitude] ?: 39.9042 }
    val gpsLongitude: Flow<Double> = context.emulatorDataStore.data.map { it[K.gpsLongitude] ?: 116.4074 }
    val enableProxy: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.enableProxy] ?: false }
    val proxyAddress: Flow<String> = context.emulatorDataStore.data.map { it[K.proxyAddress] ?: "" }
    val proxyPort: Flow<String> = context.emulatorDataStore.data.map { it[K.proxyPort] ?: "8080" }
    val randomizeMacOnBoot: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.randomizeMacOnBoot] ?: false }
    val usbNetworkSharing: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.usbNetworkSharing] ?: false }

    val enableKeyMapping: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.enableKeyMapping] ?: true }
    val keyMappingProfile: Flow<Int> = context.emulatorDataStore.data.map { it[K.keyMappingProfile] ?: 0 }
    val useRawMouseInput: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.useRawMouseInput] ?: false }
    val touchSimMode: Flow<Int> = context.emulatorDataStore.data.map { it[K.touchSimMode] ?: 1 }
    val gamepadSupport: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.gamepadSupport] ?: false }
    val reverseScroll: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.reverseScroll] ?: false }

    val enableAudio: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.enableAudio] ?: true }
    val outputDevice: Flow<Int> = context.emulatorDataStore.data.map { it[K.outputDevice] ?: 0 }
    val volume: Flow<Int> = context.emulatorDataStore.data.map { it[K.volume] ?: 80 }
    val enableMicrophone: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.enableMicrophone] ?: false }
    val micDevice: Flow<Int> = context.emulatorDataStore.data.map { it[K.micDevice] ?: 0 }
    val micGain: Flow<Int> = context.emulatorDataStore.data.map { it[K.micGain] ?: 0 }
    val audioLatencyMode: Flow<Int> = context.emulatorDataStore.data.map { it[K.audioLatencyMode] ?: 0 }

    val shortcutToggleWindow: Flow<String> = context.emulatorDataStore.data.map { it[K.shortcutToggleWindow] ?: "Ctrl+Shift+Q" }
    val shortcutFullscreen: Flow<String> = context.emulatorDataStore.data.map { it[K.shortcutFullscreen] ?: "F11" }
    val shortcutRotate: Flow<String> = context.emulatorDataStore.data.map { it[K.shortcutRotate] ?: "Ctrl+F12" }
    val shortcutScreenshot: Flow<String> = context.emulatorDataStore.data.map { it[K.shortcutScreenshot] ?: "Ctrl+S" }
    val shortcutVolumeUp: Flow<String> = context.emulatorDataStore.data.map { it[K.shortcutVolumeUp] ?: "Ctrl+Up" }
    val shortcutVolumeDown: Flow<String> = context.emulatorDataStore.data.map { it[K.shortcutVolumeDown] ?: "Ctrl+Down" }
    val shortcutHome: Flow<String> = context.emulatorDataStore.data.map { it[K.shortcutHome] ?: "Home" }
    val shortcutBack: Flow<String> = context.emulatorDataStore.data.map { it[K.shortcutBack] ?: "Escape" }
    val shortcutRecentApps: Flow<String> = context.emulatorDataStore.data.map { it[K.shortcutRecentApps] ?: "Ctrl+Tab" }

    val updateChannel: Flow<Int> = context.emulatorDataStore.data.map { it[K.updateChannel] ?: 0 }
    val autoDownloadUpdate: Flow<Boolean> = context.emulatorDataStore.data.map { it[K.autoDownloadUpdate] ?: false }
    val themeMode: Flow<Int> = context.emulatorDataStore.data.map { it[K.themeMode] ?: 0 }
    val accentColor: Flow<Int> = context.emulatorDataStore.data.map { it[K.accentColor] ?: 0 }

    suspend fun setEmulatorName(v: String) = context.emulatorDataStore.edit { it[K.emulatorName] = v }
    suspend fun setAutoCheckUpdate(v: Boolean) = context.emulatorDataStore.edit { it[K.autoCheckUpdate] = v }
    suspend fun setAllowBackgroundRun(v: Boolean) = context.emulatorDataStore.edit { it[K.allowBackgroundRun] = v }
    suspend fun setStartFullscreen(v: Boolean) = context.emulatorDataStore.edit { it[K.startFullscreen] = v }
    suspend fun setSystemLanguage(v: Int) = context.emulatorDataStore.edit { it[K.systemLanguage] = v }
    suspend fun setLogLevel(v: Int) = context.emulatorDataStore.edit { it[K.logLevel] = v }
    suspend fun setAutoSendCrashReport(v: Boolean) = context.emulatorDataStore.edit { it[K.autoSendCrashReport] = v }

    suspend fun setResolution(v: Int) = context.emulatorDataStore.edit { it[K.resolution] = v }
    suspend fun setCustomWidth(v: Int) = context.emulatorDataStore.edit { it[K.customWidth] = v }
    suspend fun setCustomHeight(v: Int) = context.emulatorDataStore.edit { it[K.customHeight] = v }
    suspend fun setDpi(v: Int) = context.emulatorDataStore.edit { it[K.dpi] = v }
    suspend fun setRenderEngine(v: Int) = context.emulatorDataStore.edit { it[K.renderEngine] = v }
    suspend fun setFrameRateLimit(v: Int) = context.emulatorDataStore.edit { it[K.frameRateLimit] = v }
    suspend fun setWindowMode(v: Int) = context.emulatorDataStore.edit { it[K.windowMode] = v }
    suspend fun setAutoScaleHighDpi(v: Boolean) = context.emulatorDataStore.edit { it[K.autoScaleHighDpi] = v }
    suspend fun setShowTouchPosition(v: Boolean) = context.emulatorDataStore.edit { it[K.showTouchPosition] = v }
    suspend fun setScreenCornerRadius(v: Int) = context.emulatorDataStore.edit { it[K.screenCornerRadius] = v }

    suspend fun setCpuCores(v: Int) = context.emulatorDataStore.edit { it[K.cpuCores] = v }
    suspend fun setMemorySize(v: Int) = context.emulatorDataStore.edit { it[K.memorySize] = v }
    suspend fun setDiskCacheSize(v: Int) = context.emulatorDataStore.edit { it[K.diskCacheSize] = v }
    suspend fun setEnableVTAcceleration(v: Boolean) = context.emulatorDataStore.edit { it[K.enableVTAcceleration] = v }
    suspend fun setEnableBridgeNetwork(v: Boolean) = context.emulatorDataStore.edit { it[K.enableBridgeNetwork] = v }
    suspend fun setDiskWriteMode(v: Int) = context.emulatorDataStore.edit { it[K.diskWriteMode] = v }
    suspend fun setLimitCpuOnBackground(v: Boolean) = context.emulatorDataStore.edit { it[K.limitCpuOnBackground] = v }
    suspend fun setFastBoot(v: Boolean) = context.emulatorDataStore.edit { it[K.fastBoot] = v }

    suspend fun setSharedFolders(v: String) = context.emulatorDataStore.edit { it[K.sharedFolders] = v }
    suspend fun setSharedFolderReadOnly(v: Boolean) = context.emulatorDataStore.edit { it[K.sharedFolderReadOnly] = v }
    suspend fun setClipboardMode(v: Int) = context.emulatorDataStore.edit { it[K.clipboardMode] = v }
    suspend fun setDragDropAction(v: Int) = context.emulatorDataStore.edit { it[K.dragDropAction] = v }
    suspend fun setInternalStorageUsed(v: String) = context.emulatorDataStore.edit { it[K.internalStorageUsed] = v }
    suspend fun setSdCardEnabled(v: Boolean) = context.emulatorDataStore.edit { it[K.sdCardEnabled] = v }
    suspend fun setSdCardSize(v: Int) = context.emulatorDataStore.edit { it[K.sdCardSize] = v }

    suspend fun setNetworkMode(v: Int) = context.emulatorDataStore.edit { it[K.networkMode] = v }
    suspend fun setDnsServer(v: String) = context.emulatorDataStore.edit { it[K.dnsServer] = v }
    suspend fun setSimulateNetwork(v: Boolean) = context.emulatorDataStore.edit { it[K.simulateNetwork] = v }
    suspend fun setNetworkLatency(v: Int) = context.emulatorDataStore.edit { it[K.networkLatency] = v }
    suspend fun setPacketLossRate(v: Int) = context.emulatorDataStore.edit { it[K.packetLossRate] = v }
    suspend fun setSimulateGps(v: Boolean) = context.emulatorDataStore.edit { it[K.simulateGps] = v }
    suspend fun setGpsLatitude(v: Double) = context.emulatorDataStore.edit { it[K.gpsLatitude] = v }
    suspend fun setGpsLongitude(v: Double) = context.emulatorDataStore.edit { it[K.gpsLongitude] = v }
    suspend fun setEnableProxy(v: Boolean) = context.emulatorDataStore.edit { it[K.enableProxy] = v }
    suspend fun setProxyAddress(v: String) = context.emulatorDataStore.edit { it[K.proxyAddress] = v }
    suspend fun setProxyPort(v: String) = context.emulatorDataStore.edit { it[K.proxyPort] = v }
    suspend fun setRandomizeMacOnBoot(v: Boolean) = context.emulatorDataStore.edit { it[K.randomizeMacOnBoot] = v }
    suspend fun setUsbNetworkSharing(v: Boolean) = context.emulatorDataStore.edit { it[K.usbNetworkSharing] = v }

    suspend fun setEnableKeyMapping(v: Boolean) = context.emulatorDataStore.edit { it[K.enableKeyMapping] = v }
    suspend fun setKeyMappingProfile(v: Int) = context.emulatorDataStore.edit { it[K.keyMappingProfile] = v }
    suspend fun setUseRawMouseInput(v: Boolean) = context.emulatorDataStore.edit { it[K.useRawMouseInput] = v }
    suspend fun setTouchSimMode(v: Int) = context.emulatorDataStore.edit { it[K.touchSimMode] = v }
    suspend fun setGamepadSupport(v: Boolean) = context.emulatorDataStore.edit { it[K.gamepadSupport] = v }
    suspend fun setReverseScroll(v: Boolean) = context.emulatorDataStore.edit { it[K.reverseScroll] = v }

    suspend fun setEnableAudio(v: Boolean) = context.emulatorDataStore.edit { it[K.enableAudio] = v }
    suspend fun setOutputDevice(v: Int) = context.emulatorDataStore.edit { it[K.outputDevice] = v }
    suspend fun setVolume(v: Int) = context.emulatorDataStore.edit { it[K.volume] = v }
    suspend fun setEnableMicrophone(v: Boolean) = context.emulatorDataStore.edit { it[K.enableMicrophone] = v }
    suspend fun setMicDevice(v: Int) = context.emulatorDataStore.edit { it[K.micDevice] = v }
    suspend fun setMicGain(v: Int) = context.emulatorDataStore.edit { it[K.micGain] = v }
    suspend fun setAudioLatencyMode(v: Int) = context.emulatorDataStore.edit { it[K.audioLatencyMode] = v }

    suspend fun setShortcutToggleWindow(v: String) = context.emulatorDataStore.edit { it[K.shortcutToggleWindow] = v }
    suspend fun setShortcutFullscreen(v: String) = context.emulatorDataStore.edit { it[K.shortcutFullscreen] = v }
    suspend fun setShortcutRotate(v: String) = context.emulatorDataStore.edit { it[K.shortcutRotate] = v }
    suspend fun setShortcutScreenshot(v: String) = context.emulatorDataStore.edit { it[K.shortcutScreenshot] = v }
    suspend fun setShortcutVolumeUp(v: String) = context.emulatorDataStore.edit { it[K.shortcutVolumeUp] = v }
    suspend fun setShortcutVolumeDown(v: String) = context.emulatorDataStore.edit { it[K.shortcutVolumeDown] = v }
    suspend fun setShortcutHome(v: String) = context.emulatorDataStore.edit { it[K.shortcutHome] = v }
    suspend fun setShortcutBack(v: String) = context.emulatorDataStore.edit { it[K.shortcutBack] = v }
    suspend fun setShortcutRecentApps(v: String) = context.emulatorDataStore.edit { it[K.shortcutRecentApps] = v }

    suspend fun setUpdateChannel(v: Int) = context.emulatorDataStore.edit { it[K.updateChannel] = v }
    suspend fun setAutoDownloadUpdate(v: Boolean) = context.emulatorDataStore.edit { it[K.autoDownloadUpdate] = v }
    suspend fun setThemeMode(v: Int) = context.emulatorDataStore.edit { it[K.themeMode] = v }
    suspend fun setAccentColor(v: Int) = context.emulatorDataStore.edit { it[K.accentColor] = v }

    suspend fun resetAll() = context.emulatorDataStore.edit { it.clear() }
}
