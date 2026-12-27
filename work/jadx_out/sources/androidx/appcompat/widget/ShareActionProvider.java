package androidx.appcompat.widget;

import O.AbstractC0070c;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.google.android.renderscript.R;
import l.SubMenuC1873C;
import m.C1932p;
import m.C1941u;

/* loaded from: classes.dex */
public class ShareActionProvider extends AbstractC0070c {

    /* renamed from: b, reason: collision with root package name */
    public final Context f5203b;

    public ShareActionProvider(Context context) {
        this.f5203b = context;
    }

    @Override // O.AbstractC0070c
    public final boolean a() {
        return true;
    }

    @Override // O.AbstractC0070c
    public final View c() {
        Context context = this.f5203b;
        C1941u c1941u = new C1941u(context);
        if (!c1941u.isInEditMode()) {
            c1941u.setActivityChooserModel(C1932p.c(context));
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.actionModeShareDrawable, typedValue, true);
        c1941u.setExpandActivityOverflowButtonDrawable(c2.a.q(context, typedValue.resourceId));
        c1941u.setProvider(this);
        c1941u.setDefaultActionButtonContentDescription(R.string.abc_shareactionprovider_share_with_application);
        c1941u.setExpandActivityOverflowButtonContentDescription(R.string.abc_shareactionprovider_share_with);
        return c1941u;
    }

    @Override // O.AbstractC0070c
    public final void f(SubMenuC1873C subMenuC1873C) {
        subMenuC1873C.clear();
        Context context = this.f5203b;
        C1932p c6 = C1932p.c(context);
        context.getPackageManager();
        int e = c6.e();
        int min = Math.min(e, 4);
        if (min <= 0) {
            if (min < e) {
                subMenuC1873C.addSubMenu(0, min, min, context.getString(R.string.abc_activity_chooser_view_see_all));
                if (e > 0) {
                    c6.d(0);
                    throw null;
                }
                return;
            }
            return;
        }
        c6.d(0);
        throw null;
    }
}
