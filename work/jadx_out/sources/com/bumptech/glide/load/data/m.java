package com.bumptech.glide.load.data;

import a1.C0156f;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class m implements f {

    /* renamed from: a, reason: collision with root package name */
    public final C0156f f6842a;

    public m(C0156f c0156f) {
        this.f6842a = c0156f;
    }

    @Override // com.bumptech.glide.load.data.f
    public final Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.f
    public final g b(Object obj) {
        return new i((InputStream) obj, this.f6842a);
    }
}
