package com.google.android.gms.internal.ads;

import androidx.fragment.app.AbstractC0189f;

/* renamed from: com.google.android.gms.internal.ads.wx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1414wx extends AbstractC0189f {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f15244m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1414wx(int i6, byte[] bArr) {
        super(bArr);
        this.f15244m = i6;
    }

    @Override // androidx.fragment.app.AbstractC0189f
    public final AbstractC1370vx g(int i6, byte[] bArr) {
        switch (this.f15244m) {
            case 0:
                return new C1326ux(bArr, i6, 0);
            default:
                return new C1326ux(bArr, i6, 1);
        }
    }
}
