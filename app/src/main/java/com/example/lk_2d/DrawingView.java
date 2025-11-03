package com.example.lk_2d;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.graphics.Path;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Random;


public class DrawingView extends View {
    Paint paint;
    Paint fillPaint;


    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(Color.BLUE);
        drawRect(canvas, 0, 1300,1080,2300,Color.YELLOW, 1 );//поле
        drawRect(canvas,100,1100,600, 1600, Color.LTGRAY,1);//стены дома
        drawRect(canvas,210,1300,400, 1600, Color.DKGRAY,1);//дверь
        drawCircle(canvas, 230, 1450, 10, Color.RED,1);//ручка двери
        drawTriangle(canvas, 350,750,60,1100,640,1100, Color.MAGENTA,1);//крыша дома
        drawCircle(canvas,350,983, 70,Color.GREEN, 2 );//окошко крыши
        drawCircle(canvas,350,983, 67,Color.BLUE, 1 );//окошко стекло крыши
        drawStraightLine(canvas,280,983,420,983,Color.GREEN);//г. рама окна
        drawStraightLine(canvas,350,913,350,1053,Color.GREEN);//в. рама окна
        //чел
        drawCircle(canvas,590,1750,50,Color.BLACK,1);
        drawStraightLine(canvas,590,1970,590,1800,Color.BLACK);//тело
        drawStraightLine(canvas,590,1970,550,2050,Color.BLACK);//ножка левая
        drawStraightLine(canvas,590,1830,520,1940,Color.BLACK);//ручка левая
        drawStraightLine(canvas,590,1970,630,2050,Color.BLACK);//ножка правая
        drawStraightLine(canvas,590,1830,660,1940,Color.BLACK);//ручка правая
        //челиха
        drawCircle(canvas,730,1750,50,Color.BLACK,1);
        drawStraightLine(canvas,730,1970,730,1800,Color.BLACK);//тело
        drawStraightLine(canvas,730,1970,690,2050,Color.BLACK);//ножка левая
        drawStraightLine(canvas,730,1830,660,1940,Color.BLACK);//ручка левая
        drawStraightLine(canvas,730,1970,770,2050,Color.BLACK);//ножка правая
        drawStraightLine(canvas,730,1830,800,1940,Color.BLACK);//ручка правая
        drawTrapezoid(canvas,725,1820,735,1820,760,2000,700,2000,Color.WHITE,1);
        //дождь
        Random random = new Random();
        int numberOfDrops = 40; // Количество капель дождя

        // Определяем границы, где может появляться дождь
        int topY = 300;     // Верхняя граница (чуть ниже облаков)
        int bottomY = 750;  // Нижняя граница (уровень начала крыши)
        int leftX = 0;      // Левая граница экрана
        int rightX = 1080;  // Правая граница экрана

        // Анализируем диагональ одной капли:
        int dropLengthX = 40;
        int dropLengthY = -55;

        for (int i = 0; i < numberOfDrops; i++) {
            // Генерируем случайную начальную позицию для каждой капли
            int startX = random.nextInt(rightX - leftX) + leftX;
            int startY = random.nextInt(bottomY - topY) + topY;

            // Конечная точка рассчитывается из начальной, чтобы сохранить диагональ
            int endX = startX + dropLengthX;
            int endY = startY + dropLengthY;

            // Рисуем одну случайную каплю
            drawStraightLine(canvas, startX, startY, endX, endY, Color.CYAN);
        }
        //облачко
        drawCircle(canvas,210,150, 60, Color.LTGRAY, 1);
        drawCircle(canvas,310,150, 60, Color.LTGRAY, 1);
        drawCircle(canvas,260,120, 60, Color.LTGRAY, 1);
        drawCircle(canvas,190,180, 60, Color.LTGRAY, 1);
        drawCircle(canvas,260,180, 60, Color.LTGRAY, 1);
        drawCircle(canvas,330,180, 60, Color.LTGRAY, 1);
        //облачко
        drawCircle(canvas,510,250, 60, Color.LTGRAY, 1);
        drawCircle(canvas,610,250, 60, Color.LTGRAY, 1);
        drawCircle(canvas,560,220, 60, Color.LTGRAY, 1);
        drawCircle(canvas,490,280, 60, Color.LTGRAY, 1);
        drawCircle(canvas,560,280, 60, Color.LTGRAY, 1);
        drawCircle(canvas,630,280, 60, Color.LTGRAY, 1);
        //облачко
        drawCircle(canvas,810,150, 60, Color.LTGRAY, 1);
        drawCircle(canvas,910,150, 60, Color.LTGRAY, 1);
        drawCircle(canvas,860,120, 60, Color.LTGRAY, 1);
        drawCircle(canvas,790,180, 60, Color.LTGRAY, 1);
        drawCircle(canvas,860,180, 60, Color.LTGRAY, 1);
        drawCircle(canvas,930,180, 60, Color.LTGRAY, 1);





    }
    void drawRect(Canvas canvas,int left, int top, int right, int bottom, int color,int number) {
        Rect rect = new Rect(left, top, right, bottom);
        switch (number){
            case 1:
                fillPaint.setColor(color);
                canvas.drawRect(rect, fillPaint);
                break;
            case 2:
                paint.setColor(color);
                canvas.drawRect(rect, paint);
                break;

        }
    }
    private void drawCircle(Canvas canvas, int cx, int cy, int radius, int color, int number) {
        switch (number){
            case 1:
                fillPaint.setColor(color);
                canvas.drawCircle(cx, cy, radius, fillPaint);
                break;
            case 2:
                paint.setColor(color);
                canvas.drawCircle(cx, cy, radius, paint);
                break;
        }

    }

    private void drawTriangle(Canvas canvas, int x1, int y1, int x2, int y2, int x3, int y3, int color, int number) {
        // 1. Создаем объект Path. Это как "карандаш", которым мы ведем по невидимой бумаге.
        Path path = new Path();
        path.moveTo(x1, y1); // Перемещаем "карандаш" в первую точку (не рисуя)
        path.lineTo(x2, y2); // Рисуем линию ко второй точке
        path.lineTo(x3, y3); // Рисуем линию к третьей точке
        path.close();        // Замыкаем путь, соединяя последнюю точку с первой

        // 2. Выбираем, чем рисовать (заливкой или обводкой)
        switch (number) {
            case 1: // Заливка
                fillPaint.setColor(color);
                canvas.drawPath(path, fillPaint);
                break;
            case 2: // Обводка
                paint.setColor(color);
                canvas.drawPath(path, paint);
                break;
        }
    }
    private void drawTrapezoid(Canvas canvas, int x1, int y1, int x2, int y2, int x3, int y3,int x4, int y4, int color, int number) {
        // 1. Создаем объект Path. Это как "карандаш", которым мы ведем по невидимой бумаге.
        Path path = new Path();
        path.moveTo(x1, y1); // Перемещаем "карандаш" в первую точку (не рисуя)
        path.lineTo(x2, y2); // Рисуем линию ко второй точке
        path.lineTo(x3, y3);// Рисуем линию к третьей точке
        path.lineTo(x4, y4);
        path.close();        // Замыкаем путь, соединяя последнюю точку с первой

        // 2. Выбираем, чем рисовать (заливкой или обводкой)
        switch (number) {
            case 1: // Заливка
                fillPaint.setColor(color);
                canvas.drawPath(path, fillPaint);
                break;
            case 2: // Обводка
                paint.setColor(color);
                canvas.drawPath(path, paint);
                break;
        }
    }



    private void drawStraightLine(Canvas canvas, int x, int y, int sx, int sy, int color) {
        paint.setColor(color);
        canvas.drawLine(x,y,sx,sy,paint);

    }
    public DrawingView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        createPaint();
    }
    public DrawingView(Context context, @Nullable AttributeSet attrs, int defStyleattr) {
        super(context, attrs,defStyleattr);
        createPaint();
    }


    void createPaint(){
        setLayerType(LAYER_TYPE_HARDWARE,null);
        paint= new Paint();
        paint.setColor(Color.RED);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dp(2));

        fillPaint= new Paint();
        fillPaint.setColor(Color.BLACK);
        fillPaint.setStyle(Paint.Style.FILL);
    }


    private float dp(int i) {
        return getResources().getDisplayMetrics().density*i;
    }


}

