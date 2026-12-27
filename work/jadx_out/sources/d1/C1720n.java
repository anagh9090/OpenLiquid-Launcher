package d1;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;

/* renamed from: d1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1720n implements com.bumptech.glide.load.data.e {

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f21076n = {"_data"};

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21077k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f21078l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f21079m;

    public /* synthetic */ C1720n(int i6, Object obj, Object obj2) {
        this.f21077k = i6;
        this.f21078l = obj;
        this.f21079m = obj2;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        switch (this.f21077k) {
            case 0:
                return File.class;
            default:
                return ((C1702B) this.f21079m).b();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        int i6 = this.f21077k;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int c() {
        switch (this.f21077k) {
            case 0:
                return 1;
            default:
                return 1;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i6 = this.f21077k;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d dVar) {
        Object wrap;
        switch (this.f21077k) {
            case 0:
                Cursor query = ((Context) this.f21078l).getContentResolver().query((Uri) this.f21079m, f21076n, null, null, null);
                String str = null;
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            str = query.getString(query.getColumnIndexOrThrow("_data"));
                        }
                        query.close();
                    } catch (Throwable th) {
                        query.close();
                        throw th;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    dVar.g(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.f21079m)));
                    return;
                }
                dVar.h(new File(str));
                return;
            default:
                C1702B c1702b = (C1702B) this.f21079m;
                byte[] bArr = (byte[]) this.f21078l;
                switch (c1702b.f21045k) {
                    case 1:
                        wrap = ByteBuffer.wrap(bArr);
                        break;
                    default:
                        wrap = new ByteArrayInputStream(bArr);
                        break;
                }
                dVar.h(wrap);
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
