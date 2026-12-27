package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface LE {
    ByteBuffer a(int i6);

    int b();

    void c(int i6);

    void d();

    MediaFormat f();

    void g(int i6);

    void h(int i6, int i7, long j6, int i8);

    void i(Bundle bundle);

    boolean j(TE te);

    void l();

    void n(int i6, C0990nB c0990nB, long j6);

    void o(Surface surface);

    int p(MediaCodec.BufferInfo bufferInfo);

    void q(int i6, long j6);

    ByteBuffer y(int i6);
}
