package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.Qf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0355Qf implements InterfaceC0343Of {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9853a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f9854b;

    public /* synthetic */ C0355Qf(com.google.android.gms.ads.internal.util.H h6, int i6) {
        this.f9853a = i6;
        this.f9854b = h6;
    }

    private final void b(HashMap hashMap) {
        boolean parseBoolean = Boolean.parseBoolean((String) hashMap.get("content_url_opted_out"));
        com.google.android.gms.ads.internal.util.H h6 = this.f9854b;
        h6.s();
        synchronized (h6.f6970a) {
            try {
                if (h6.f6988u == parseBoolean) {
                    return;
                }
                h6.f6988u = parseBoolean;
                SharedPreferences.Editor editor = h6.g;
                if (editor != null) {
                    editor.putBoolean("content_url_opted_out", parseBoolean);
                    h6.g.apply();
                }
                h6.t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0343Of
    public final void a(HashMap hashMap) {
        switch (this.f9853a) {
            case 0:
                b(hashMap);
                return;
            default:
                boolean parseBoolean = Boolean.parseBoolean((String) hashMap.get("content_vertical_opted_out"));
                com.google.android.gms.ads.internal.util.H h6 = this.f9854b;
                h6.s();
                synchronized (h6.f6970a) {
                    try {
                        if (h6.f6989v != parseBoolean) {
                            h6.f6989v = parseBoolean;
                            SharedPreferences.Editor editor = h6.g;
                            if (editor != null) {
                                editor.putBoolean("content_vertical_opted_out", parseBoolean);
                                h6.g.apply();
                            }
                            h6.t();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
