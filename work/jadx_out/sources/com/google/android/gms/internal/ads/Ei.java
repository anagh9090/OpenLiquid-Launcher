package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final /* synthetic */ class Ei implements InterfaceC1531zi {

    /* renamed from: k, reason: collision with root package name */
    public final String f7904k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7905l;

    public /* synthetic */ Ei(String str, String str2) {
        this.f7904k = str;
        this.f7905l = str2;
    }

    public static Ei a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                return new Ei(str, str2);
            }
            throw new IllegalArgumentException("Version is null or empty");
        }
        throw new IllegalArgumentException("Name is null or empty");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        ((Gi) obj).j(this.f7904k, this.f7905l);
    }
}
