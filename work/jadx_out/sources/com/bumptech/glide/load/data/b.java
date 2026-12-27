package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class b implements e {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6820k;

    /* renamed from: l, reason: collision with root package name */
    public Object f6821l;

    /* renamed from: m, reason: collision with root package name */
    public final Comparable f6822m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f6823n;

    public /* synthetic */ b(int i6, Comparable comparable, Object obj) {
        this.f6820k = i6;
        this.f6823n = obj;
        this.f6822m = comparable;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        switch (this.f6820k) {
            case 0:
                Object obj = this.f6821l;
                if (obj != null) {
                    try {
                        g(obj);
                    } catch (IOException unused) {
                        return;
                    }
                }
                return;
            default:
                Object obj2 = this.f6821l;
                if (obj2 != null) {
                    try {
                        g(obj2);
                        return;
                    } catch (IOException unused2) {
                        return;
                    }
                }
                return;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int c() {
        switch (this.f6820k) {
            case 0:
                return 1;
            default:
                return 1;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i6 = this.f6820k;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void d(com.bumptech.glide.h hVar, d dVar) {
        switch (this.f6820k) {
            case 0:
                try {
                    Object h6 = h((AssetManager) this.f6823n, (String) this.f6822m);
                    this.f6821l = h6;
                    dVar.h(h6);
                    return;
                } catch (IOException e) {
                    Log.isLoggable("AssetPathFetcher", 3);
                    dVar.g(e);
                    return;
                }
            default:
                try {
                    Object i6 = i((Uri) this.f6822m, (ContentResolver) this.f6823n);
                    this.f6821l = i6;
                    dVar.h(i6);
                    return;
                } catch (FileNotFoundException e4) {
                    Log.isLoggable("LocalUriFetcher", 3);
                    dVar.g(e4);
                    return;
                }
        }
    }

    public abstract void g(Object obj);

    public abstract Object h(AssetManager assetManager, String str);

    public abstract Object i(Uri uri, ContentResolver contentResolver);

    private final void e() {
    }

    private final void f() {
    }
}
