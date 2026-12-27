package d1;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: d1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1711e implements com.bumptech.glide.load.data.e {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21059k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f21060l;

    public /* synthetic */ C1711e(int i6, Object obj) {
        this.f21059k = i6;
        this.f21060l = obj;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        switch (this.f21059k) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.f21060l.getClass();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        int i6 = this.f21059k;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int c() {
        switch (this.f21059k) {
            case 0:
                return 1;
            default:
                return 1;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i6 = this.f21059k;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d dVar) {
        switch (this.f21059k) {
            case 0:
                try {
                    dVar.h(s1.b.a((File) this.f21060l));
                    return;
                } catch (IOException e) {
                    Log.isLoggable("ByteBufferFileLoader", 3);
                    dVar.g(e);
                    return;
                }
            default:
                dVar.h(this.f21060l);
                return;
        }
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
