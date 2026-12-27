package B2;

import android.app.job.JobInfo;
import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import android.view.PointerIcon;
import com.google.android.gms.internal.ads.C1526zd;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ JobInfo.TriggerContentUri b(Uri uri, int i6) {
        return new JobInfo.TriggerContentUri(uri, i6);
    }

    public static /* bridge */ /* synthetic */ LocaleList f(Object obj) {
        return (LocaleList) obj;
    }

    public static /* bridge */ /* synthetic */ PointerIcon h(Object obj) {
        return (PointerIcon) obj;
    }

    public static /* synthetic */ void l() {
    }

    public static /* synthetic */ void s(c1.e eVar) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || eVar != ForkJoinPool.commonPool()) && !(isTerminated = eVar.isTerminated())) {
            eVar.shutdown();
            boolean z5 = false;
            while (!isTerminated) {
                try {
                    isTerminated = eVar.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z5) {
                        eVar.shutdownNow();
                        z5 = true;
                    }
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void t(C1526zd c1526zd) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || c1526zd != ForkJoinPool.commonPool()) && !(isTerminated = c1526zd.isTerminated())) {
            c1526zd.shutdown();
            boolean z5 = false;
            while (!isTerminated) {
                try {
                    isTerminated = c1526zd.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z5) {
                        c1526zd.shutdownNow();
                        z5 = true;
                    }
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void u(ExecutorService executorService) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || executorService != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            executorService.shutdown();
            boolean z5 = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z5) {
                        executorService.shutdownNow();
                        z5 = true;
                    }
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
