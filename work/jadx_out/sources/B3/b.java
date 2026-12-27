package B3;

import android.content.pm.ActivityInfo;
import com.luutinhit.launcher6.Q2;

/* loaded from: classes.dex */
public final class b extends Q2 {

    /* renamed from: C, reason: collision with root package name */
    public ActivityInfo f536C;

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final String toString() {
        ActivityInfo activityInfo = this.f536C;
        return "PendingAddShortcutInfo package=" + activityInfo.packageName + ", name=" + activityInfo.name;
    }
}
