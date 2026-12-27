package com.google.android.gms.internal.ads;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Ur extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10473a;

    /* renamed from: b, reason: collision with root package name */
    public final AudioManager f10474b;

    /* renamed from: c, reason: collision with root package name */
    public float f10475c;

    /* renamed from: d, reason: collision with root package name */
    public final C0576ds f10476d;

    public Ur(Handler handler, Context context, C0576ds c0576ds) {
        super(handler);
        this.f10473a = context;
        this.f10474b = (AudioManager) context.getSystemService("audio");
        this.f10476d = c0576ds;
    }

    public final float a() {
        AudioManager audioManager = this.f10474b;
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        float f6 = 0.0f;
        if (streamMaxVolume > 0) {
            if (streamVolume <= 0) {
                return 0.0f;
            }
            f6 = streamVolume / streamMaxVolume;
            if (f6 > 1.0f) {
                return 1.0f;
            }
        }
        return f6;
    }

    public final void b() {
        float f6 = this.f10475c;
        C0576ds c0576ds = this.f10476d;
        c0576ds.f11910a = f6;
        if (c0576ds.f11912c == null) {
            c0576ds.f11912c = Xr.f10972c;
        }
        Iterator it = Collections.unmodifiableCollection(c0576ds.f11912c.f10974b).iterator();
        while (it.hasNext()) {
            AbstractC0664fs abstractC0664fs = ((Pr) it.next()).f9789d;
            K.v(abstractC0664fs.a(), "setDeviceVolume", Float.valueOf(f6), abstractC0664fs.f12187a);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        super.onChange(z5);
        float a6 = a();
        if (a6 != this.f10475c) {
            this.f10475c = a6;
            b();
        }
    }
}
