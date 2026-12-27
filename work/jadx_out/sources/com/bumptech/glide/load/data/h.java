package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import f3.C1740a;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class h implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6828a;

    public /* synthetic */ h(int i6) {
        this.f6828a = i6;
    }

    @Override // com.bumptech.glide.load.data.f
    public final Class a() {
        switch (this.f6828a) {
            case 0:
                throw new UnsupportedOperationException("Not implemented");
            case 1:
                return ParcelFileDescriptor.class;
            default:
                return ByteBuffer.class;
        }
    }

    @Override // com.bumptech.glide.load.data.f
    public final g b(Object obj) {
        switch (this.f6828a) {
            case 0:
                return new i(obj);
            case 1:
                return new i((ParcelFileDescriptor) obj);
            default:
                return new C1740a((ByteBuffer) obj);
        }
    }
}
