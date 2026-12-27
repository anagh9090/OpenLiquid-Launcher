package com.google.android.gms.internal.ads;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class Vq {

    /* renamed from: b, reason: collision with root package name */
    public final int f10735b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10736c;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f10734a = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final C0794ir f10737d = new C0794ir();

    public Vq(int i6, int i7) {
        this.f10735b = i6;
        this.f10736c = i7;
    }

    public final void a() {
        while (true) {
            LinkedList linkedList = this.f10734a;
            if (!linkedList.isEmpty()) {
                C0445ar c0445ar = (C0445ar) linkedList.getFirst();
                A1.r.f67A.f75j.getClass();
                if (System.currentTimeMillis() - c0445ar.f11365d >= this.f10736c) {
                    C0794ir c0794ir = this.f10737d;
                    c0794ir.f12556f++;
                    c0794ir.f12553b.f12407l++;
                    linkedList.remove();
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
