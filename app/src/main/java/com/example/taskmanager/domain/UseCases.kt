package com.example.taskmanager.domain

import com.example.taskmanager.AppProcess
import com.example.taskmanager.DeviceSpecs
import com.example.taskmanager.SystemMonitorRepository
import com.example.taskmanager.SystemStats
import com.example.taskmanager.benchmark.CpuBenchmarkEngine
import com.example.taskmanager.benchmark.CpuBenchmarkResult
import com.example.taskmanager.benchmark.FullDeviceStressTestEngine
import com.example.taskmanager.benchmark.GpuBenchmarkEngine
import com.example.taskmanager.benchmark.GpuBenchmarkResult
import com.example.taskmanager.benchmark.StressTestResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchTelemetryUseCase @Inject constructor(
    private val repository: SystemMonitorRepository
) {
    fun getRealTimeStats(): Flow<SystemStats> = repository.getRealTimeStats()
    fun getDeviceSpecs(): DeviceSpecs = repository.getDeviceSpecs()
    suspend fun getRunningProcesses(): List<AppProcess> = repository.getRunningProcesses()
}

class RunFullDeviceStressTestUseCase @Inject constructor(
    private val engine: FullDeviceStressTestEngine
) {
    suspend operator fun invoke(
        onProgress: (phase: String, progress: Float, timeRemainingSec: Int, currentHistory: List<Float>) -> Unit
    ): StressTestResult {
        return engine.runStressTest(onProgress)
    }
}

class RunCpuBenchmarkUseCase @Inject constructor(
    private val engine: CpuBenchmarkEngine
) {
    suspend operator fun invoke(
        onProgress: suspend (phase: String, progress: Float) -> Unit
    ): CpuBenchmarkResult {
        return engine.runBenchmark(onProgress)
    }
}

class RunGpuBenchmarkUseCase @Inject constructor(
    private val engine: GpuBenchmarkEngine
) {
    suspend operator fun invoke(
        onProgress: suspend (phase: String, progress: Float) -> Unit
    ): GpuBenchmarkResult {
        return engine.runBenchmark(onProgress)
    }
}

class ManageProcessesUseCase @Inject constructor(
    private val repository: SystemMonitorRepository
) {
    suspend fun killProcess(packageName: String, pid: Int): Boolean {
        repository.endTask(packageName, pid)
        return true
    }
}
