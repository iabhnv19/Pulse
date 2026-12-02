package com.example.taskmanager.di

import android.content.Context
import com.example.taskmanager.SystemMonitorRepository
import com.example.taskmanager.benchmark.CpuBenchmarkEngine
import com.example.taskmanager.benchmark.FullDeviceStressTestEngine
import com.example.taskmanager.benchmark.GpuBenchmarkEngine
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideSystemMonitorRepository(
        @ApplicationContext context: Context
    ): SystemMonitorRepository {
        return SystemMonitorRepository(context)
    }

    @Provides
    @Singleton
    fun provideFullDeviceStressTestEngine(
        @ApplicationContext context: Context
    ): FullDeviceStressTestEngine {
        return FullDeviceStressTestEngine(context)
    }

    @Provides
    @Singleton
    fun provideCpuBenchmarkEngine(): CpuBenchmarkEngine {
        return CpuBenchmarkEngine()
    }

    @Provides
    @Singleton
    fun provideGpuBenchmarkEngine(): GpuBenchmarkEngine {
        return GpuBenchmarkEngine()
    }
}
