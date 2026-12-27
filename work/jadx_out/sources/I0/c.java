package I0;

import android.os.Build;
import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class c implements f {

    /* renamed from: c, reason: collision with root package name */
    public static final HashSet f1528c = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final String f1529a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1530b;

    public c(String str, String str2) {
        this.f1529a = str;
        this.f1530b = str2;
        f1528c.add(this);
    }

    public abstract boolean a();

    public boolean b() {
        HashSet hashSet = a.f1526a;
        String str = this.f1530b;
        if (!hashSet.contains(str)) {
            String str2 = Build.TYPE;
            if ((!"eng".equals(str2) && !"userdebug".equals(str2)) || !hashSet.contains(str.concat(":dev"))) {
                return false;
            }
            return true;
        }
        return true;
    }
}
