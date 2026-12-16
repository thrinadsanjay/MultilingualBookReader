package com.multilingualbookreader.storage

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class VoiceSampleMimeTest {
    @Test
    fun recognisesRecorderOutputAndWav() {
        val m4a = byteArrayOf(0, 0, 0, 0x1C) + "ftypM4A ".toByteArray()
        assertThat(sniffVoiceMime(m4a, "wav")).isEqualTo("audio/mp4")
        assertThat(sniffVoiceMime("RIFF....WAVE".toByteArray(), "m4a")).isEqualTo("audio/wav")
        assertThat(sniffVoiceMime("ID3".toByteArray() + byteArrayOf(4), "bin")).isEqualTo("audio/mpeg")
    }

    @Test
    fun binaryHeadersThatAreNotTextDoNotCrash() {
        val bytes = byteArrayOf(0xFF.toByte(), 0xFB.toByte(), 0xC3.toByte(), 0xA9.toByte(), 0xC3.toByte(), 0xA9.toByte(), 1, 2)
        assertThat(sniffVoiceMime(bytes, "")).isEqualTo("audio/mp4")
        assertThat(sniffVoiceMime(ByteArray(0), "")).isEqualTo("audio/mp4")
    }
}
