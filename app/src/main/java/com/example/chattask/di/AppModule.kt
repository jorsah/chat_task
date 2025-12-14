package com.example.chattask.di

import android.content.Context
import com.example.chattask.data.ChatRepositoryImpl
import com.example.chattask.domain.repository.ChatRepository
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
    fun provideChatRepository(@ApplicationContext context: Context): ChatRepository {
        return ChatRepositoryImpl(context)
    }
}