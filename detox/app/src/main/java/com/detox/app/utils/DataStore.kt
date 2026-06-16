package com.detox.app.utils

import android.content.Context
import androidx.datastore.core.MultiProcessDataStoreFactory
import androidx.datastore.core.Serializer
import com.google.gson.Gson
import com.detox.app.data.models.AppGroup
import com.detox.app.data.models.ManualFocusGroup
import com.detox.app.data.models.Settings
import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.lang.reflect.Type
import kotlin.jvm.java

class GsonSerializer<T>(
    private val gson: Gson,
    private val type: Type,
    override val defaultValue: T
) : Serializer<T> {

    override suspend fun readFrom(input: InputStream): T {
        return try {
            gson.fromJson(input.readBytes().decodeToString(), type) ?: defaultValue
        } catch (e: Exception) {
            e.printStackTrace()
            defaultValue
        }
    }

    override suspend fun writeTo(t: T, output: OutputStream) {
        output.write(gson.toJson(t).toByteArray())
    }
}

class DataStoreManager(private val context: Context) {
    private val gson = Gson()

    companion object {
        @Volatile
        private var INSTANCE: androidx.datastore.core.DataStore<Settings>? = null

        fun getSettingsDataStore(context: Context, gson: Gson): androidx.datastore.core.DataStore<Settings> {
            return INSTANCE ?: synchronized(this) {
                val instance = MultiProcessDataStoreFactory.create(
                    serializer = GsonSerializer(
                        gson = gson,
                        type = Settings::class.java,
                        defaultValue = Settings()
                    ),
                    produceFile = { File(context.applicationContext.filesDir, "datastore/settings.json") }
                )
                INSTANCE = instance
                instance
            }
        }
    }

    // One DataStore for everything
    private val settingsDataStore = getSettingsDataStore(context, gson)

    // Access the flow exactly like before
    val settings = settingsDataStore.data

    suspend fun updateAppGroups(newGroups: List<AppGroup>) {
        settingsDataStore.updateData { it.copy(blockedAppGroups = newGroups) }
    }

    suspend fun updateManualFocusGroups(newGroup: List<ManualFocusGroup>){
        settingsDataStore.updateData { it.copy(manualFocusGroups = newGroup) }
    }

    suspend fun updateAutoFocusGroups(newGroups: List<com.detox.app.data.models.AutoFocusGroup>) {
        settingsDataStore.updateData { it.copy(autoFocusGroups = newGroups) }
    }
    
    suspend fun setManualFocusStateToActive(focusGroupId:String, durationInMs: Long){
        settingsDataStore.updateData { it.copy(activeManualFocusGroupId = Pair(focusGroupId, System.currentTimeMillis() + durationInMs)) }
    }
    suspend fun setManualFocusStateToInactive(){
        settingsDataStore.updateData { it.copy(activeManualFocusGroupId = Pair(null, 0)) }
    }

    suspend fun updateReelBlockerConfig(config: com.detox.app.data.models.ReelBlocker) {
        settingsDataStore.updateData { it.copy(reelBlockerConfig = config) }
    }

    suspend fun updateKeywordBlockerConfig(config: com.detox.app.data.models.KeywordBlocker) {
        settingsDataStore.updateData { it.copy(keywordBlockerConfig = config) }
    }

    suspend fun updateReelCounterState(isActive: Boolean) {
        settingsDataStore.updateData { it.copy(isReelCounterOn = isActive) }
    }

    suspend fun updateGrayscaleGroups(newGroups: List<com.detox.app.data.models.GrayscaleGroup>) {
        settingsDataStore.updateData { it.copy(grayscaleGroups = newGroups) }
    }

    suspend fun updateUsageTrackerIgnoredApps(newApps: List<String>) {
        settingsDataStore.updateData { it.copy(usageTrackerIgnoredApps = newApps) }
    }

    suspend fun updateMindfulMessageConfig(config: com.detox.app.data.models.MindfulMessageConfig) {
        settingsDataStore.updateData { it.copy(mindfulMessageConfig = config) }
    }

    suspend fun updateViewBlockerConfig(config: com.detox.app.data.models.ViewBlockerConfig) {
        settingsDataStore.updateData { it.copy(viewBlockerConfig = config) }
    }

    suspend fun updateReelCounterOverlayConfig(config: com.detox.app.data.models.ReelCounterOverlayConfig) {
        settingsDataStore.updateData { it.copy(reelCounterOverlayConfig = config) }
    }
}
