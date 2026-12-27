package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.hy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0758hy implements InterfaceC0888ky {

    /* renamed from: a, reason: collision with root package name */
    public final String f12413a;

    /* renamed from: b, reason: collision with root package name */
    public final C0857kA f12414b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC1296uA f12415c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12416d;
    public final Uz e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f12417f;

    public C0758hy(String str, C0857kA c0857kA, AbstractC1296uA abstractC1296uA, int i6, Uz uz, Integer num) {
        this.f12413a = str;
        this.f12414b = c0857kA;
        this.f12415c = abstractC1296uA;
        this.f12416d = i6;
        this.e = uz;
        this.f12417f = num;
    }

    public static C0758hy a(String str, AbstractC1296uA abstractC1296uA, int i6, Uz uz, Integer num) {
        if (uz == Uz.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new C0758hy(str, AbstractC1108py.a(str), abstractC1296uA, i6, uz, num);
    }
}
