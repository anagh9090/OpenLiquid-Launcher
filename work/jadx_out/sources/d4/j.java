package d4;

import android.content.Context;
import android.text.TextUtils;
import com.luutinhit.weather.network.n;
import java.util.List;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public final /* synthetic */ class j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f21174a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f21175b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f21176c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f21177d;
    public final /* synthetic */ String e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f21178f;
    public final /* synthetic */ boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f21179h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f21180i;

    public /* synthetic */ j(m mVar, Context context, double d6, double d7, String str, boolean z5, boolean z6, String str2, int i6) {
        this.f21174a = mVar;
        this.f21175b = context;
        this.f21176c = d6;
        this.f21177d = d7;
        this.e = str;
        this.f21178f = z5;
        this.g = z6;
        this.f21179h = str2;
        this.f21180i = i6;
    }

    public final void a(final List list) {
        final m mVar = this.f21174a;
        mVar.getClass();
        f4.e eVar = AbstractC2142f.f24195b;
        final String str = this.f21179h;
        final int i6 = this.f21180i;
        final Context context = this.f21175b;
        final double d6 = this.f21176c;
        final double d7 = this.f21177d;
        final String str2 = this.e;
        final boolean z5 = this.f21178f;
        final boolean z6 = this.g;
        eVar.b(new Runnable() { // from class: d4.g
            @Override // java.lang.Runnable
            public final void run() {
                m mVar2 = m.this;
                mVar2.getClass();
                String f6 = m.f(list);
                boolean isEmpty = TextUtils.isEmpty(f6);
                Context context2 = context;
                double d8 = d6;
                double d9 = d7;
                String str3 = str2;
                if (!isEmpty) {
                    n.G(context2, f6, d8, d9, str3);
                }
                mVar2.g(context2, f6, d8, d9, z5, z6, str, str3, i6);
            }
        });
    }
}
