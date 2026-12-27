package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;

/* renamed from: com.google.android.gms.internal.ads.Yd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0401Yd implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final AudioManager f11049a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0329Md f11050b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11051c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11052d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public float f11053f = 1.0f;

    public C0401Yd(Context context, AbstractC0329Md abstractC0329Md) {
        this.f11049a = (AudioManager) context.getSystemService("audio");
        this.f11050b = abstractC0329Md;
    }

    public final void a() {
        boolean z5 = this.f11052d;
        AbstractC0329Md abstractC0329Md = this.f11050b;
        boolean z6 = false;
        AudioManager audioManager = this.f11049a;
        if (z5 && !this.e && this.f11053f > 0.0f) {
            if (!this.f11051c) {
                if (audioManager != null) {
                    if (audioManager.requestAudioFocus(this, 3, 2) == 1) {
                        z6 = true;
                    }
                    this.f11051c = z6;
                }
                abstractC0329Md.m();
                return;
            }
            return;
        }
        if (this.f11051c) {
            if (audioManager != null) {
                if (audioManager.abandonAudioFocus(this) == 0) {
                    z6 = true;
                }
                this.f11051c = z6;
            }
            abstractC0329Md.m();
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i6) {
        boolean z5;
        if (i6 > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f11051c = z5;
        this.f11050b.m();
    }
}
