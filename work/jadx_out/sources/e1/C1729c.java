package e1;

import X0.i;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.h;
import com.bumptech.glide.load.data.e;
import d1.r;
import d1.s;
import java.io.File;
import java.io.FileNotFoundException;

/* renamed from: e1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1729c implements e {

    /* renamed from: u, reason: collision with root package name */
    public static final String[] f21264u = {"_data"};

    /* renamed from: k, reason: collision with root package name */
    public final Context f21265k;

    /* renamed from: l, reason: collision with root package name */
    public final s f21266l;

    /* renamed from: m, reason: collision with root package name */
    public final s f21267m;

    /* renamed from: n, reason: collision with root package name */
    public final Uri f21268n;

    /* renamed from: o, reason: collision with root package name */
    public final int f21269o;

    /* renamed from: p, reason: collision with root package name */
    public final int f21270p;

    /* renamed from: q, reason: collision with root package name */
    public final i f21271q;

    /* renamed from: r, reason: collision with root package name */
    public final Class f21272r;

    /* renamed from: s, reason: collision with root package name */
    public volatile boolean f21273s;

    /* renamed from: t, reason: collision with root package name */
    public volatile e f21274t;

    public C1729c(Context context, s sVar, s sVar2, Uri uri, int i6, int i7, i iVar, Class cls) {
        this.f21265k = context.getApplicationContext();
        this.f21266l = sVar;
        this.f21267m = sVar2;
        this.f21268n = uri;
        this.f21269o = i6;
        this.f21270p = i7;
        this.f21271q = iVar;
        this.f21272r = cls;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return this.f21272r;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        e eVar = this.f21274t;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int c() {
        return 1;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f21273s = true;
        e eVar = this.f21274t;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void d(h hVar, com.bumptech.glide.load.data.d dVar) {
        try {
            e e = e();
            if (e == null) {
                dVar.g(new IllegalArgumentException("Failed to build fetcher for: " + this.f21268n));
            } else {
                this.f21274t = e;
                if (this.f21273s) {
                    cancel();
                } else {
                    e.d(hVar, dVar);
                }
            }
        } catch (FileNotFoundException e4) {
            dVar.g(e4);
        }
    }

    public final e e() {
        boolean isExternalStorageLegacy;
        int checkSelfPermission;
        r a6;
        isExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        Context context = this.f21265k;
        i iVar = this.f21271q;
        int i6 = this.f21270p;
        int i7 = this.f21269o;
        if (isExternalStorageLegacy) {
            Uri uri = this.f21268n;
            try {
                Cursor query = context.getContentResolver().query(uri, f21264u, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            String string = query.getString(query.getColumnIndexOrThrow("_data"));
                            if (!TextUtils.isEmpty(string)) {
                                File file = new File(string);
                                query.close();
                                a6 = this.f21266l.a(file, i7, i6, iVar);
                            } else {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            Uri uri2 = this.f21268n;
            boolean G4 = com.bumptech.glide.d.G(uri2);
            s sVar = this.f21267m;
            if (!G4 || !uri2.getPathSegments().contains("picker")) {
                checkSelfPermission = context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION");
                if (checkSelfPermission == 0) {
                    uri2 = MediaStore.setRequireOriginal(uri2);
                }
                a6 = sVar.a(uri2, i7, i6, iVar);
            } else {
                a6 = sVar.a(uri2, i7, i6, iVar);
            }
        }
        if (a6 == null) {
            return null;
        }
        return a6.f21086c;
    }
}
