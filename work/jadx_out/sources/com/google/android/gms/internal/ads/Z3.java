package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class Z3 extends AbstractC1123qC {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f11108s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z3(String str, int i6) {
        super(str);
        this.f11108s = i6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1123qC
    public final void c(ByteBuffer byteBuffer) {
        switch (this.f11108s) {
            case 0:
                byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
                return;
            default:
                return;
        }
    }

    private final void e(ByteBuffer byteBuffer) {
    }
}
