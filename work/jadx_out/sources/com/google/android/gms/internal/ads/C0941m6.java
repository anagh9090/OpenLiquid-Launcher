package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import java.io.PushbackInputStream;

/* renamed from: com.google.android.gms.internal.ads.m6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0941m6 extends PushbackInputStream implements AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Qq f13084k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0941m6(Qq qq, ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream) {
        super(autoCloseInputStream, 1);
        this.f13084k = qq;
    }

    @Override // java.io.PushbackInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        com.bumptech.glide.manager.w.r((com.bumptech.glide.manager.w) this.f13084k.f9902n);
        super.close();
    }
}
