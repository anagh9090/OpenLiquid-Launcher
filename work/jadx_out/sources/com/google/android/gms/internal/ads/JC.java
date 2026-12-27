package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;

/* loaded from: classes.dex */
public final class JC {

    /* renamed from: a, reason: collision with root package name */
    public final AudioManager f8850a;

    /* renamed from: b, reason: collision with root package name */
    public final IC f8851b;

    /* renamed from: c, reason: collision with root package name */
    public WC f8852c;

    /* renamed from: d, reason: collision with root package name */
    public int f8853d;
    public float e = 1.0f;

    public JC(Context context, Handler handler, WC wc) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.f8850a = audioManager;
        this.f8852c = wc;
        this.f8851b = new IC(this, handler);
        this.f8853d = 0;
    }

    public final void a() {
        if (this.f8853d == 0) {
            return;
        }
        if (AbstractC1230sp.f14158a < 26) {
            this.f8850a.abandonAudioFocus(this.f8851b);
        }
        b(0);
    }

    public final void b(int i6) {
        float f6;
        if (this.f8853d != i6) {
            this.f8853d = i6;
            if (i6 == 3) {
                f6 = 0.2f;
            } else {
                f6 = 1.0f;
            }
            if (this.e != f6) {
                this.e = f6;
                WC wc = this.f8852c;
                if (wc != null) {
                    ZC zc = wc.f10780k;
                    zc.q1(1, 2, Float.valueOf(zc.f11162V * zc.f11147G.e));
                }
            }
        }
    }
}
