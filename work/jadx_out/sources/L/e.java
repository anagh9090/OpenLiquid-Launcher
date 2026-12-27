package L;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class e implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2022k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f2023l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f2024m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2025n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f2026o;

    public /* synthetic */ e(String str, Context context, Object obj, int i6, int i7) {
        this.f2022k = i7;
        this.f2023l = str;
        this.f2024m = context;
        this.f2026o = obj;
        this.f2025n = i6;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i6 = this.f2025n;
        Object obj = this.f2026o;
        Context context = this.f2024m;
        String str = this.f2023l;
        switch (this.f2022k) {
            case 0:
                Object[] objArr = {(d) obj};
                ArrayList arrayList = new ArrayList(1);
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2);
                arrayList.add(obj2);
                return h.b(str, context, Collections.unmodifiableList(arrayList), i6);
            default:
                try {
                    return h.b(str, context, (List) obj, i6);
                } catch (Throwable unused) {
                    return new g(-3);
                }
        }
    }
}
