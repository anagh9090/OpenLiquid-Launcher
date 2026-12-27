package s3;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.compat.q;
import com.luutinhit.launcher6.f3;
import java.text.Collator;
import java.util.Comparator;
import java.util.HashMap;
import w3.C2191m;

/* renamed from: s3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2118g implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final com.luutinhit.launcher6.compat.c f24059k;

    /* renamed from: l, reason: collision with root package name */
    public final PackageManager f24060l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f24061m = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public final Collator f24062n = Collator.getInstance();

    /* renamed from: o, reason: collision with root package name */
    public final q f24063o = q.b();

    public C2118g(Context context) {
        this.f24059k = com.luutinhit.launcher6.compat.c.f(context);
        this.f24060l = context.getPackageManager();
    }

    public final C2191m a(Object obj) {
        if (obj instanceof C1561c2) {
            C1561c2 c1561c2 = (C1561c2) obj;
            return new C2191m(((AppWidgetProviderInfo) c1561c2).provider, this.f24059k.h(c1561c2));
        }
        ActivityInfo activityInfo = ((ResolveInfo) obj).activityInfo;
        return new C2191m(new ComponentName(activityInfo.packageName, activityInfo.name), q.b());
    }

    public final String b(Object obj) {
        if (obj instanceof C1561c2) {
            return f3.J(this.f24059k.j((C1561c2) obj));
        }
        try {
            return f3.J(((ResolveInfo) obj).loadLabel(this.f24060l));
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C2191m a6 = a(obj);
        C2191m a7 = a(obj2);
        q qVar = a6.f24800b;
        q qVar2 = this.f24063o;
        boolean equals = qVar2.equals(qVar);
        boolean equals2 = qVar2.equals(a7.f24800b);
        if (!equals && equals2) {
            return 1;
        }
        if (equals && !equals2) {
            return -1;
        }
        HashMap hashMap = this.f24061m;
        String str = (String) hashMap.get(a6);
        String str2 = (String) hashMap.get(a7);
        if (str == null) {
            str = b(obj);
            hashMap.put(a6, str);
        }
        if (str2 == null) {
            str2 = b(obj2);
            hashMap.put(a7, str2);
        }
        return this.f24062n.compare(str, str2);
    }
}
