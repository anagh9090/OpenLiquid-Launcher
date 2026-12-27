package D3;

import android.os.Trace;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1016k;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5 = true;
        int i6 = 0;
        switch (this.f1016k) {
            case 0:
                ArrayList arrayList = v.f1018b;
                if (arrayList.isEmpty()) {
                    v.f1020d = false;
                    return;
                }
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    ArrayList arrayList2 = v.f1018b;
                    Object obj = arrayList2.get(size);
                    I4.d.d(obj, "get(...)");
                    View view = (View) obj;
                    if (view.isAttachedToWindow() && view.getVisibility() == 0 && view.getWindowVisibility() == 0) {
                        if (view.isShown() && view.getGlobalVisibleRect(v.f1019c)) {
                            view.invalidate();
                        }
                    } else {
                        arrayList2.remove(size);
                    }
                }
                if (!v.f1018b.isEmpty()) {
                    v.f1017a.postDelayed(this, Math.max(100L, 1000 - (System.currentTimeMillis() % 1000)));
                    return;
                } else {
                    v.f1020d = false;
                    return;
                }
            case 1:
                try {
                    int i7 = K.i.f1809a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (androidx.emoji2.text.h.f5959j == null) {
                        z5 = false;
                    }
                    if (z5) {
                        androidx.emoji2.text.h.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i8 = K.i.f1809a;
                    Trace.endSection();
                    throw th;
                }
            case 2:
                return;
            default:
                ArrayList arrayList3 = new ArrayList(q4.n.f23538d.keySet());
                int size2 = arrayList3.size();
                while (i6 < size2) {
                    Object obj2 = arrayList3.get(i6);
                    i6++;
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) obj2;
                    if (scheduledThreadPoolExecutor.isShutdown()) {
                        q4.n.f23538d.remove(scheduledThreadPoolExecutor);
                    } else {
                        scheduledThreadPoolExecutor.purge();
                    }
                }
                return;
        }
    }

    public String toString() {
        switch (this.f1016k) {
            case 2:
                return "EmptyRunnable";
            default:
                return super.toString();
        }
    }

    private final void a() {
    }
}
