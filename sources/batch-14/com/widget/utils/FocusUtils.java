package com.widget.utils;

import android.app.Activity;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class FocusUtils {
    public static boolean curFocusViewIsValid(View view, View view2) {
        if (view2 == null) {
            return false;
        }
        Rect rectFindLocationWithView = findLocationWithView((ViewGroup) view.getParent(), view2);
        return (rectFindLocationWithView.right + view2.getWidth()) + 50 <= 1920 && rectFindLocationWithView.left >= 0;
    }

    public static View getCurFocusView(Activity activity) {
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            return null;
        }
        View selectedView = currentFocus instanceof ListView ? ((ListView) currentFocus).getSelectedView() : null;
        if (currentFocus instanceof GridView) {
            selectedView = ((GridView) currentFocus).getSelectedView();
        }
        return selectedView != null ? selectedView : currentFocus;
    }

    public static Rect findLocationWithView(ViewGroup viewGroup, View view) {
        Rect rect = new Rect();
        viewGroup.offsetDescendantRectToMyCoords(view, rect);
        return rect;
    }

    public static boolean hasNextView(View view, Activity activity, KeyEvent keyEvent) {
        int i;
        View viewFocusSearch;
        switch (keyEvent.getKeyCode()) {
            case 19:
                i = 33;
                break;
            case 20:
                i = 130;
                break;
            case 21:
                i = 17;
                break;
            case 22:
                i = 66;
                break;
            default:
                return false;
        }
        View curFocusView = getCurFocusView(activity);
        if (curFocusView == null || (viewFocusSearch = curFocusView.focusSearch(i)) == null || (viewFocusSearch instanceof Button) || (viewFocusSearch instanceof ImageView)) {
            return false;
        }
        return true;
    }

    public static boolean nextFocusViewIsValid(View view, Activity activity, KeyEvent keyEvent) {
        int i;
        View viewFocusSearch;
        switch (keyEvent.getKeyCode()) {
            case 19:
                i = 33;
                break;
            case 20:
                i = 130;
                break;
            case 21:
                i = 17;
                break;
            case 22:
                i = 66;
                break;
            default:
                return false;
        }
        View curFocusView = getCurFocusView(activity);
        if (curFocusView == null || (viewFocusSearch = curFocusView.focusSearch(i)) == null) {
            return false;
        }
        Rect rectFindLocationWithView = findLocationWithView((ViewGroup) view.getParent(), viewFocusSearch);
        if (rectFindLocationWithView.right + viewFocusSearch.getWidth() + 50 > 1920 || rectFindLocationWithView.left < 0) {
            return false;
        }
        return true;
    }

    public static View getCurFocusView(View view) {
        if (view == null) {
            return null;
        }
        View selectedView = view instanceof ListView ? ((ListView) view).getSelectedView() : null;
        if (view instanceof GridView) {
            selectedView = ((GridView) view).getSelectedView();
        }
        return selectedView != null ? selectedView : view;
    }
}
