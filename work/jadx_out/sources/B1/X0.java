package B1;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import z1.InterfaceC2266a;

/* loaded from: classes.dex */
public final class X0 implements InterfaceC2266a {

    /* renamed from: k, reason: collision with root package name */
    public static final X0 f362k = new Object();

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f2, code lost:
    
        if (r2.contains(r1) == false) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f9  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.util.Comparator] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static V0 a(Context context, C0053y0 c0053y0) {
        List list;
        boolean z5;
        Context applicationContext;
        String str;
        int i6;
        String str2;
        c0053y0.getClass();
        Set set = c0053y0.f456b;
        if (!set.isEmpty()) {
            list = Collections.unmodifiableList(new ArrayList(set));
        } else {
            list = null;
        }
        u1.l lVar = (u1.l) E0.f().g;
        E1.f fVar = C0035p.f435f.f436a;
        String o5 = E1.f.o(context);
        int i7 = 0;
        if (!c0053y0.e.contains(o5)) {
            lVar.getClass();
            if (!new ArrayList(lVar.f24278a).contains(o5)) {
                z5 = false;
                Bundle bundle = c0053y0.f457c.getBundle(AdMobAdapter.class.getName());
                applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    String packageName = applicationContext.getPackageName();
                    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                    while (true) {
                        i6 = i7 + 1;
                        if (i6 < stackTrace.length) {
                            StackTraceElement stackTraceElement = stackTrace[i7];
                            String className = stackTraceElement.getClassName();
                            if (!"loadAd".equalsIgnoreCase(stackTraceElement.getMethodName()) || (!E1.f.f1062c.equalsIgnoreCase(className) && !E1.f.f1063d.equalsIgnoreCase(className) && !E1.f.e.equalsIgnoreCase(className) && !E1.f.f1064f.equalsIgnoreCase(className) && !E1.f.g.equalsIgnoreCase(className) && !E1.f.f1065h.equalsIgnoreCase(className))) {
                                i7 = i6;
                            }
                        } else {
                            str2 = null;
                            break;
                        }
                    }
                    str2 = stackTrace[i6].getClassName();
                    if (packageName != null) {
                        StringTokenizer stringTokenizer = new StringTokenizer(packageName, ".");
                        StringBuilder sb = new StringBuilder();
                        if (stringTokenizer.hasMoreElements()) {
                            sb.append(stringTokenizer.nextToken());
                            for (int i8 = 2; i8 > 0 && stringTokenizer.hasMoreElements(); i8--) {
                                sb.append(".");
                                sb.append(stringTokenizer.nextToken());
                            }
                            packageName = sb.toString();
                        }
                        if (str2 != null) {
                        }
                    }
                    str2 = null;
                    str = str2;
                } else {
                    str = null;
                }
                ((u1.l) E0.f().g).getClass();
                int max = Math.max(c0053y0.f458d, -1);
                String str3 = (String) Collections.max(Arrays.asList(null, ""), new Object());
                ArrayList arrayList = new ArrayList(c0053y0.f455a);
                return new V0(8, -1L, bundle, -1, list, z5, max, false, null, null, null, null, c0053y0.f457c, c0053y0.f459f, Collections.unmodifiableList(new ArrayList(c0053y0.g)), null, str, c0053y0.f460h, null, -1, str3, arrayList, c0053y0.f461i, null, u.f.a(1), c0053y0.f462j);
            }
        }
        z5 = true;
        Bundle bundle2 = c0053y0.f457c.getBundle(AdMobAdapter.class.getName());
        applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
        }
        ((u1.l) E0.f().g).getClass();
        int max2 = Math.max(c0053y0.f458d, -1);
        String str32 = (String) Collections.max(Arrays.asList(null, ""), new Object());
        ArrayList arrayList2 = new ArrayList(c0053y0.f455a);
        return new V0(8, -1L, bundle2, -1, list, z5, max2, false, null, null, null, null, c0053y0.f457c, c0053y0.f459f, Collections.unmodifiableList(new ArrayList(c0053y0.g)), null, str, c0053y0.f460h, null, -1, str32, arrayList2, c0053y0.f461i, null, u.f.a(1), c0053y0.f462j);
    }
}
