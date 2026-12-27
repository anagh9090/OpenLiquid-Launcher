package Y0;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.h;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.data.j;
import d1.C1702B;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b implements e {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4099k;

    /* renamed from: l, reason: collision with root package name */
    public final Comparable f4100l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f4101m;

    /* renamed from: n, reason: collision with root package name */
    public Object f4102n;

    public /* synthetic */ b(int i6, Comparable comparable, Object obj) {
        this.f4099k = i6;
        this.f4100l = comparable;
        this.f4101m = obj;
    }

    public static b e(Context context, Uri uri, c cVar) {
        return new b(0, uri, new d(com.bumptech.glide.c.b(context).f6757m.b().f(), cVar, com.bumptech.glide.c.b(context).f6758n, context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        switch (this.f4099k) {
            case 0:
                return InputStream.class;
            case 1:
                ((C1702B) this.f4101m).getClass();
                return InputStream.class;
            default:
                return ((C1702B) this.f4101m).b();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        switch (this.f4099k) {
            case 0:
                InputStream inputStream = (InputStream) this.f4102n;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
                return;
            case 1:
                try {
                    ((ByteArrayInputStream) this.f4102n).close();
                    return;
                } catch (IOException unused2) {
                    return;
                }
            default:
                Object obj = this.f4102n;
                if (obj != null) {
                    try {
                        switch (((C1702B) this.f4101m).f21045k) {
                            case 8:
                                ((ParcelFileDescriptor) obj).close();
                                break;
                            default:
                                ((InputStream) obj).close();
                                break;
                        }
                        return;
                    } catch (IOException unused3) {
                        return;
                    }
                }
                return;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int c() {
        switch (this.f4099k) {
            case 0:
                return 1;
            case 1:
                return 1;
            default:
                return 1;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i6 = this.f4099k;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void d(h hVar, com.bumptech.glide.load.data.d dVar) {
        Object open;
        switch (this.f4099k) {
            case 0:
                try {
                    InputStream i6 = i();
                    this.f4102n = i6;
                    dVar.h(i6);
                    return;
                } catch (FileNotFoundException e) {
                    Log.isLoggable("MediaStoreThumbFetcher", 3);
                    dVar.g(e);
                    return;
                }
            case 1:
                try {
                    ByteArrayInputStream a6 = C1702B.a((String) this.f4100l);
                    this.f4102n = a6;
                    dVar.h(a6);
                    return;
                } catch (IllegalArgumentException e4) {
                    dVar.g(e4);
                    return;
                }
            default:
                try {
                    C1702B c1702b = (C1702B) this.f4101m;
                    File file = (File) this.f4100l;
                    switch (c1702b.f21045k) {
                        case 8:
                            open = ParcelFileDescriptor.open(file, 268435456);
                            break;
                        default:
                            open = new FileInputStream(file);
                            break;
                    }
                    this.f4102n = open;
                    dVar.h(open);
                    return;
                } catch (FileNotFoundException e6) {
                    Log.isLoggable("FileLoader", 3);
                    dVar.g(e6);
                    return;
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0027, code lost:
    
        if (r5 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x003b, code lost:
    
        if (r5 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0029, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002c, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InputStream i() {
        Cursor cursor;
        InputStream openInputStream;
        int u4;
        Uri uri = (Uri) this.f4100l;
        d dVar = (d) this.f4101m;
        Cursor cursor2 = null;
        r4 = null;
        r4 = null;
        InputStream inputStream = null;
        try {
            cursor = dVar.f4103a.a(uri);
        } catch (SecurityException unused) {
            cursor = null;
        } catch (Throwable th) {
            th = th;
            if (cursor2 != null) {
            }
            throw th;
        }
        if (cursor != null) {
            try {
                try {
                } catch (SecurityException unused2) {
                    if (Log.isLoggable("ThumbStreamOpener", 3)) {
                        Objects.toString(uri);
                    }
                }
                if (cursor.moveToFirst()) {
                    String str = cursor.getString(0);
                    cursor.close();
                    boolean isEmpty = TextUtils.isEmpty(str);
                    ContentResolver contentResolver = dVar.f4105c;
                    try {
                        if (!isEmpty) {
                            File file = new File(str);
                            if (file.exists() && 0 < file.length()) {
                                Uri fromFile = Uri.fromFile(file);
                                try {
                                    openInputStream = contentResolver.openInputStream(fromFile);
                                    if (openInputStream != null) {
                                        try {
                                            inputStream = contentResolver.openInputStream(uri);
                                            u4 = e2.e.u(dVar.f4106d, inputStream, dVar.f4104b);
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (IOException unused3) {
                                                }
                                            }
                                        } catch (IOException | NullPointerException unused4) {
                                            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                                Objects.toString(uri);
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (IOException unused5) {
                                                }
                                            }
                                        }
                                        if (u4 != -1) {
                                            return new j(openInputStream, u4);
                                        }
                                        return openInputStream;
                                    }
                                    u4 = -1;
                                    if (u4 != -1) {
                                    }
                                } catch (NullPointerException e) {
                                    throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e));
                                }
                            }
                        }
                        if (openInputStream != null) {
                        }
                        u4 = -1;
                        if (u4 != -1) {
                        }
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused6) {
                            }
                        }
                        throw th2;
                    }
                    openInputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        }
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
