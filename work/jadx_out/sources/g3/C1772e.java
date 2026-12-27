package g3;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.f3;

/* renamed from: g3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1772e extends View.AccessibilityDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f21517a;

    /* renamed from: b, reason: collision with root package name */
    public final Workspace f21518b;

    public C1772e(Workspace workspace) {
        int i6;
        SparseArray sparseArray = new SparseArray();
        this.f21517a = sparseArray;
        this.f21518b = workspace;
        Context context = workspace.getContext();
        boolean z5 = f3.z(context.getResources());
        int i7 = R.string.action_move_screen_left;
        if (z5) {
            i6 = R.string.action_move_screen_right;
        } else {
            i6 = R.string.action_move_screen_left;
        }
        sparseArray.put(R.id.action_move_screen_backwards, new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_screen_backwards, context.getText(i6)));
        sparseArray.put(R.id.action_move_screen_forwards, new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_screen_forwards, context.getText(z5 ? i7 : R.string.action_move_screen_right)));
    }

    public final void a(int i6, View view) {
        Workspace workspace = this.f21518b;
        workspace.d0();
        workspace.removeView(view);
        workspace.addView(view, i6);
        workspace.X();
        workspace.announceForAccessibility(workspace.getContext().getText(R.string.screen_moved));
        workspace.u1();
        view.performAccessibilityAction(64, null);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Workspace workspace = this.f21518b;
        int indexOfChild = workspace.indexOfChild(view);
        int lastNormalPageIndex = workspace.getLastNormalPageIndex();
        SparseArray sparseArray = this.f21517a;
        if (indexOfChild < lastNormalPageIndex) {
            accessibilityNodeInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) sparseArray.get(R.id.action_move_screen_forwards));
        }
        if (indexOfChild > workspace.getFirstNormalPageIndex()) {
            accessibilityNodeInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) sparseArray.get(R.id.action_move_screen_backwards));
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
        if (view != null) {
            Workspace workspace = this.f21518b;
            if (i6 == 64) {
                workspace.setCurrentPage(workspace.indexOfChild(view));
            } else {
                if (i6 == R.id.action_move_screen_forwards) {
                    a(workspace.indexOfChild(view) + 1, view);
                    return true;
                }
                if (i6 == R.id.action_move_screen_backwards) {
                    a(workspace.indexOfChild(view) - 1, view);
                    return true;
                }
            }
        }
        return super.performAccessibilityAction(view, i6, bundle);
    }
}
