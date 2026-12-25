package com.open.leanback.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class g {
    private static Rect a = new Rect();

    static int a(View view, f.a aVar, int i) {
        View viewFindViewById;
        int iR;
        int height;
        int width;
        int width2;
        int width3;
        GridLayoutManager.e eVar = (GridLayoutManager.e) view.getLayoutParams();
        int i2 = aVar.a;
        if (i2 == 0 || (viewFindViewById = view.findViewById(i2)) == null) {
            viewFindViewById = view;
        }
        int paddingBottom = aVar.c;
        if (i == 0) {
            if (view.getLayoutDirection() == 1) {
                if (viewFindViewById == view) {
                    width2 = eVar.s(viewFindViewById);
                } else {
                    width2 = viewFindViewById.getWidth();
                }
                int paddingLeft = width2 - paddingBottom;
                if (aVar.e) {
                    float f = aVar.d;
                    if (f == 0.0f) {
                        paddingLeft -= viewFindViewById.getPaddingRight();
                    } else if (f == 100.0f) {
                        paddingLeft += viewFindViewById.getPaddingLeft();
                    }
                }
                if (aVar.d != -1.0f) {
                    if (viewFindViewById == view) {
                        width3 = eVar.s(viewFindViewById);
                    } else {
                        width3 = viewFindViewById.getWidth();
                    }
                    paddingLeft -= (int) ((width3 * aVar.d) / 100.0f);
                }
                if (view != viewFindViewById) {
                    Rect rect = a;
                    rect.right = paddingLeft;
                    ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect);
                    return a.right + eVar.p();
                }
                return paddingLeft;
            }
            if (aVar.e) {
                float f2 = aVar.d;
                if (f2 == 0.0f) {
                    paddingBottom += viewFindViewById.getPaddingLeft();
                } else if (f2 == 100.0f) {
                    paddingBottom -= viewFindViewById.getPaddingRight();
                }
            }
            if (aVar.d != -1.0f) {
                if (viewFindViewById == view) {
                    width = eVar.s(viewFindViewById);
                } else {
                    width = viewFindViewById.getWidth();
                }
                paddingBottom += (int) ((width * aVar.d) / 100.0f);
            }
            int i3 = paddingBottom;
            if (view != viewFindViewById) {
                Rect rect2 = a;
                rect2.left = i3;
                ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect2);
                return a.left - eVar.n();
            }
            return i3;
        }
        if (aVar.e) {
            float f3 = aVar.d;
            if (f3 == 0.0f) {
                paddingBottom += viewFindViewById.getPaddingTop();
            } else if (f3 == 100.0f) {
                paddingBottom -= viewFindViewById.getPaddingBottom();
            }
        }
        if (aVar.d != -1.0f) {
            if (viewFindViewById == view) {
                height = eVar.l(viewFindViewById);
            } else {
                height = viewFindViewById.getHeight();
            }
            paddingBottom += (int) ((height * aVar.d) / 100.0f);
        }
        if (view != viewFindViewById) {
            Rect rect3 = a;
            rect3.top = paddingBottom;
            ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect3);
            iR = a.top - eVar.r();
        } else {
            iR = paddingBottom;
        }
        if (aVar.e()) {
            return iR + viewFindViewById.getBaseline();
        }
        return iR;
    }
}
