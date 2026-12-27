package M3;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import com.luutinhit.launcher6.leftpage.widgets.CalendarWidget;
import com.luutinhit.launcher6.leftpage.widgets.FavoriteContactWidget;
import m.D0;

/* loaded from: classes.dex */
public final class a extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2123b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, Handler handler, int i6) {
        super(handler);
        this.f2122a = i6;
        this.f2123b = obj;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f2122a) {
            case 1:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z5) {
        Cursor cursor;
        Object obj = this.f2123b;
        switch (this.f2122a) {
            case 1:
                D0 d02 = (D0) obj;
                if (!d02.f3011l || (cursor = d02.f3012m) == null || cursor.isClosed()) {
                    return;
                }
                d02.f3010k = d02.f3012m.requery();
                return;
            case 2:
                super.onChange(z5);
                int i6 = CalendarWidget.f18558J1;
                CalendarWidget calendarWidget = (CalendarWidget) obj;
                if (!calendarWidget.q0() && calendarWidget.isAttachedToWindow() && calendarWidget.f18583t1) {
                    Handler handler = calendarWidget.f18563E1;
                    handler.removeCallbacksAndMessages(null);
                    handler.postDelayed(calendarWidget.f18564F1, 1500L);
                    return;
                }
                return;
            case 3:
                super.onChange(z5);
                FavoriteContactWidget favoriteContactWidget = (FavoriteContactWidget) obj;
                if (favoriteContactWidget.j1) {
                    Handler handler2 = favoriteContactWidget.f18638k1;
                    handler2.removeCallbacksAndMessages(null);
                    handler2.postDelayed(favoriteContactWidget.f18639l1, 5000L);
                    return;
                }
                return;
            default:
                super.onChange(z5);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(D0 d02) {
        super(new Handler());
        this.f2122a = 1;
        this.f2123b = d02;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z5, Uri uri) {
        switch (this.f2122a) {
            case 0:
                c cVar = (c) this.f2123b;
                if (cVar.g) {
                    return;
                }
                cVar.f2133j++;
                Handler handler = cVar.f2128c;
                A3.h hVar = cVar.f2134k;
                handler.removeCallbacks(hVar);
                handler.postDelayed(hVar, 300L);
                return;
            default:
                super.onChange(z5, uri);
                return;
        }
    }
}
