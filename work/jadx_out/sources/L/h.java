package L;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import com.luutinhit.launcher6.s3;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import r.C2044j;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final s3 f2031a = new s3(16);

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f2032b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f2033c;

    /* renamed from: d, reason: collision with root package name */
    public static final C2044j f2034d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new k(0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f2032b = threadPoolExecutor;
        f2033c = new Object();
        f2034d = new C2044j(0);
    }

    public static String a(int i6, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < list.size(); i7++) {
            sb.append(((d) list.get(i7)).e);
            sb.append("-");
            sb.append(i6);
            if (i7 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #1 {all -> 0x00b6, all -> 0x0075, all -> 0x00a7, NameNotFoundException -> 0x00ac, blocks: (B:3:0x0008, B:5:0x0010, B:10:0x0019, B:11:0x001d, B:17:0x004f, B:20:0x0058, B:22:0x005e, B:24:0x0064, B:27:0x0071, B:29:0x0092, B:32:0x009e, B:37:0x0076, B:38:0x0079, B:39:0x007a, B:42:0x008d, B:45:0x00a8, B:46:0x00ab, B:48:0x002d, B:50:0x0035, B:53:0x0039, B:55:0x003d, B:57:0x0048, B:66:0x00ac, B:26:0x006b, B:41:0x0087), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058 A[Catch: all -> 0x00b6, TRY_ENTER, TryCatch #1 {all -> 0x00b6, all -> 0x0075, all -> 0x00a7, NameNotFoundException -> 0x00ac, blocks: (B:3:0x0008, B:5:0x0010, B:10:0x0019, B:11:0x001d, B:17:0x004f, B:20:0x0058, B:22:0x005e, B:24:0x0064, B:27:0x0071, B:29:0x0092, B:32:0x009e, B:37:0x0076, B:38:0x0079, B:39:0x007a, B:42:0x008d, B:45:0x00a8, B:46:0x00ab, B:48:0x002d, B:50:0x0035, B:53:0x0039, B:55:0x003d, B:57:0x0048, B:66:0x00ac, B:26:0x006b, B:41:0x0087), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092 A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #1 {all -> 0x00b6, all -> 0x0075, all -> 0x00a7, NameNotFoundException -> 0x00ac, blocks: (B:3:0x0008, B:5:0x0010, B:10:0x0019, B:11:0x001d, B:17:0x004f, B:20:0x0058, B:22:0x005e, B:24:0x0064, B:27:0x0071, B:29:0x0092, B:32:0x009e, B:37:0x0076, B:38:0x0079, B:39:0x007a, B:42:0x008d, B:45:0x00a8, B:46:0x00ab, B:48:0x002d, B:50:0x0035, B:53:0x0039, B:55:0x003d, B:57:0x0048, B:66:0x00ac, B:26:0x006b, B:41:0x0087), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e A[Catch: all -> 0x00b6, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00b6, all -> 0x0075, all -> 0x00a7, NameNotFoundException -> 0x00ac, blocks: (B:3:0x0008, B:5:0x0010, B:10:0x0019, B:11:0x001d, B:17:0x004f, B:20:0x0058, B:22:0x005e, B:24:0x0064, B:27:0x0071, B:29:0x0092, B:32:0x009e, B:37:0x0076, B:38:0x0079, B:39:0x007a, B:42:0x008d, B:45:0x00a8, B:46:0x00ab, B:48:0x002d, B:50:0x0035, B:53:0x0039, B:55:0x003d, B:57:0x0048, B:66:0x00ac, B:26:0x006b, B:41:0x0087), top: B:2:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static g b(String str, Context context, List list, int i6) {
        Typeface typeface;
        int i7;
        Typeface u4;
        android.support.v4.media.session.i.a("getFontSync");
        s3 s3Var = f2031a;
        try {
            typeface = (Typeface) s3Var.h(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return new g(-1);
        } catch (Throwable th) {
            throw th;
        } finally {
        }
        if (typeface != null) {
            return new g(typeface);
        }
        E1.h a6 = c.a(context, list);
        int i8 = a6.f1070k;
        List list2 = (List) a6.f1071l;
        if (i8 != 0) {
            if (i8 == 1) {
                i7 = -2;
                if (i7 == 0) {
                    return new g(i7);
                }
                if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                    com.bumptech.glide.e eVar = H.e.f1418a;
                    android.support.v4.media.session.i.a("TypefaceCompat.createFromFontInfoWithFallback");
                    u4 = H.e.f1418a.v(context, list2, i6);
                    Trace.endSection();
                    if (u4 == null) {
                    }
                } else {
                    i[] iVarArr = (i[]) list2.get(0);
                    com.bumptech.glide.e eVar2 = H.e.f1418a;
                    android.support.v4.media.session.i.a("TypefaceCompat.createFromFontInfo");
                    u4 = H.e.f1418a.u(context, iVarArr, i6);
                    Trace.endSection();
                    if (u4 == null) {
                        s3Var.p(str, u4);
                        return new g(u4);
                    }
                    return new g(-3);
                }
            }
            i7 = -3;
            if (i7 == 0) {
            }
        } else {
            i[] iVarArr2 = (i[]) list2.get(0);
            if (iVarArr2 != null && iVarArr2.length != 0) {
                int length = iVarArr2.length;
                int i9 = 0;
                while (true) {
                    if (i9 < length) {
                        int i10 = iVarArr2[i9].e;
                        if (i10 != 0) {
                            if (i10 >= 0) {
                                i7 = i10;
                            }
                        } else {
                            i9++;
                        }
                    } else {
                        i7 = 0;
                        break;
                    }
                }
                if (i7 == 0) {
                }
            }
            i7 = 1;
            if (i7 == 0) {
            }
        }
    }
}
