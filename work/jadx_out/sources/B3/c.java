package B3;

import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.os.Bundle;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.Q2;

/* loaded from: classes.dex */
public final class c extends Q2 {

    /* renamed from: C, reason: collision with root package name */
    public final int f537C;

    /* renamed from: D, reason: collision with root package name */
    public final C1561c2 f538D;

    /* renamed from: E, reason: collision with root package name */
    public AppWidgetHostView f539E;

    /* renamed from: F, reason: collision with root package name */
    public Bundle f540F = null;

    public c(Launcher launcher, C1561c2 c1561c2) {
        if (c1561c2.f17849k) {
            this.f18358l = 5;
        } else {
            this.f18358l = 4;
        }
        this.f538D = c1561c2;
        this.f18356A = com.luutinhit.launcher6.compat.c.f(launcher).h(c1561c2);
        this.f17314B = ((AppWidgetProviderInfo) c1561c2).provider;
        this.f537C = ((AppWidgetProviderInfo) c1561c2).previewImage;
        this.f18363q = c1561c2.f17850l;
        this.f18364r = c1561c2.f17851m;
        this.f18365s = c1561c2.f17852n;
        this.f18366t = c1561c2.f17853o;
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final String toString() {
        return "PendingAddWidgetInfo package=" + this.f17314B.getPackageName() + ", name=" + this.f17314B.getShortClassName();
    }
}
