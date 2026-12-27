package com.luutinhit.launcher6;

import java.util.ArrayList;
import java.util.HashSet;
import s3.C2119h;

/* renamed from: com.luutinhit.launcher6.l2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1597l2 {
    void bindAllApplications(ArrayList arrayList);

    void bindAppInfosRemoved(ArrayList arrayList);

    void bindAppWidget(C1557b2 c1557b2);

    void bindAppsAdded(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4);

    void bindAppsUpdated(ArrayList arrayList);

    void bindFolders(w3.Q q5);

    void bindItems(ArrayList arrayList, int i6, int i7, boolean z5);

    void bindRestoreItemsChange(HashSet hashSet);

    void bindScreens(ArrayList arrayList);

    void bindShortcutsChanged(ArrayList arrayList, ArrayList arrayList2, com.luutinhit.launcher6.compat.q qVar);

    void bindShortcutsHidden(ArrayList arrayList, ArrayList arrayList2, com.luutinhit.launcher6.compat.q qVar);

    void bindWidgetsModel(C2119h c2119h);

    void bindWidgetsRestored(ArrayList arrayList);

    void bindWorkspaceComponentsRemoved(HashSet hashSet, HashSet hashSet2, com.luutinhit.launcher6.compat.q qVar);

    void finishBindingItems();

    int getCurrentWorkspaceScreen();

    boolean isAllAppsButtonRank(int i6);

    void notifyWidgetProvidersChanged();

    void onAllAppsChanged(ArrayList arrayList);

    void onPageBoundSynchronously(int i6);

    boolean setLoadOnResume();

    void startBinding();
}
