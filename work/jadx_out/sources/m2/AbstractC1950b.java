package m2;

import android.content.Context;
import android.os.Looper;

/* renamed from: m2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1950b {

    /* renamed from: a, reason: collision with root package name */
    public static final h f22669a = new h("LocationServices.API", new Y1.b(2), new P2.e(11));

    /* renamed from: b, reason: collision with root package name */
    public static final T1.d f22670b;

    /* renamed from: c, reason: collision with root package name */
    public static final T1.d f22671c;

    /* renamed from: d, reason: collision with root package name */
    public static final T1.d[] f22672d;

    static {
        T1.d dVar = new T1.d("name_ulr_private");
        T1.d dVar2 = new T1.d("name_sleep_segment_request");
        T1.d dVar3 = new T1.d("support_context_feature_id");
        f22670b = dVar3;
        T1.d dVar4 = new T1.d("get_current_location");
        f22671c = dVar4;
        f22672d = new T1.d[]{dVar, dVar2, dVar3, dVar4, new T1.d("get_last_activity_feature_id")};
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [U1.f, m2.a] */
    /* JADX WARN: Type inference failed for: r1v0, types: [V1.a, java.lang.Object] */
    public static C1949a a(Context context) {
        return new U1.f(context, null, f22669a, U1.b.f3534a, new U1.e(new Object(), Looper.getMainLooper()));
    }
}
