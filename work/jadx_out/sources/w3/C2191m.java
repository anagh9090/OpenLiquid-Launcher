package w3;

import android.content.ComponentName;
import java.util.Arrays;

/* renamed from: w3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2191m {

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f24799a;

    /* renamed from: b, reason: collision with root package name */
    public final com.luutinhit.launcher6.compat.q f24800b;

    /* renamed from: c, reason: collision with root package name */
    public final int f24801c;

    public C2191m(ComponentName componentName, com.luutinhit.launcher6.compat.q qVar) {
        this.f24799a = componentName;
        this.f24800b = qVar;
        this.f24801c = Arrays.hashCode(new Object[]{componentName, qVar});
    }

    public boolean equals(Object obj) {
        C2191m c2191m = (C2191m) obj;
        if (c2191m.f24799a.equals(this.f24799a) && c2191m.f24800b.equals(this.f24800b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f24801c;
    }
}
