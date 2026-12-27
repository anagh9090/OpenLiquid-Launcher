package B3;

import android.appwidget.AppWidgetHostView;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.DragLayer;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1561c2 f561k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f562l;

    public h(i iVar, C1561c2 c1561c2) {
        this.f562l = iVar;
        this.f561k = c1561c2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f562l;
        try {
            if (iVar.f569q != -1) {
                AppWidgetHostView b2 = iVar.f565m.getAppWidgetHost().b(iVar.f565m, iVar.f569q, this.f561k);
                iVar.f568p.f539E = b2;
                iVar.f569q = -1;
                b2.setVisibility(4);
                int[] M02 = iVar.f565m.getWorkspace().M0(iVar.f568p, false);
                DragLayer.LayoutParams layoutParams = new DragLayer.LayoutParams(M02[0], M02[1]);
                layoutParams.f16729c = 0;
                layoutParams.f16728b = 0;
                layoutParams.f16730d = true;
                b2.setLayoutParams(layoutParams);
                iVar.f565m.getDragLayer().addView(b2);
                iVar.f567o.setTag(iVar.f568p);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
