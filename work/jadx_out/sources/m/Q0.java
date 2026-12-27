package m;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.google.android.renderscript.R;
import t1.AbstractC2125d;

/* loaded from: classes.dex */
public final class Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f22459a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f22460b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f22461c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f22462d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f22463f;
    public final Object g;

    public Q0(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f22462d = layoutParams;
        this.e = new Rect();
        this.f22463f = new int[2];
        this.g = new int[2];
        this.f22459a = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f22460b = inflate;
        this.f22461c = (TextView) inflate.findViewById(R.id.message);
        layoutParams.setTitle(Q0.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public Q0(c1.e eVar, c1.e eVar2, c1.e eVar3, c1.e eVar4, Z0.m mVar, Z0.m mVar2) {
        this.g = AbstractC2125d.a(150, new f5.h(21, this));
        this.f22459a = eVar;
        this.f22460b = eVar2;
        this.f22461c = eVar3;
        this.f22462d = eVar4;
        this.e = mVar;
        this.f22463f = mVar2;
    }
}
