package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.ads.ek, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0612ek {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.t f12037a;

    /* renamed from: b, reason: collision with root package name */
    public final C0162a f12038b;

    /* renamed from: c, reason: collision with root package name */
    public final Wv f12039c;

    public C0612ek(com.google.android.gms.ads.internal.util.t tVar, C0162a c0162a, Wv wv) {
        this.f12037a = tVar;
        this.f12038b = c0162a;
        this.f12039c = wv;
    }

    public final Bitmap a(byte[] bArr, BitmapFactory.Options options) {
        C0162a c0162a = this.f12038b;
        c0162a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z5 = false;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        c0162a.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (decodeByteArray != null) {
            long j6 = elapsedRealtime2 - elapsedRealtime;
            int width = decodeByteArray.getWidth();
            int height = decodeByteArray.getHeight();
            int allocationByteCount = decodeByteArray.getAllocationByteCount();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                z5 = true;
            }
            StringBuilder r5 = Up.r("Decoded image w: ", width, " h:", height, " bytes: ");
            r5.append(allocationByteCount);
            r5.append(" time: ");
            r5.append(j6);
            r5.append(" on ui thread: ");
            r5.append(z5);
            com.google.android.gms.ads.internal.util.E.k(r5.toString());
        }
        return decodeByteArray;
    }
}
