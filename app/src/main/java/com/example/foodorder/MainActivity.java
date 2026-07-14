package com.example.foodorder;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private TextView cartSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout root = Ui.root(this, "订餐项目");

        LinearLayout row = Ui.row(this);
        android.widget.Button cart = Ui.button(this, "购物车");
        android.widget.Button orders = Ui.button(this, "订单记录");
        Ui.addWeighted(row, cart);
        Ui.addWeighted(row, orders);
        root.addView(row);

        cartSummary = Ui.text(this, "", 16, Color.rgb(46, 125, 50));
        root.addView(cartSummary);

        GridView gridView = new GridView(this);
        gridView.setNumColumns(2);
        gridView.setHorizontalSpacing(Ui.dp(this, 8));
        gridView.setVerticalSpacing(Ui.dp(this, 8));
        gridView.setAdapter(new DishAdapter());
        root.addView(gridView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                Ui.dp(this, 520)));

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            OrderStore.Dish dish = OrderStore.DISHES[position];
            OrderStore.addToCart(dish);
            updateSummary();
            Toast.makeText(this, dish.name + "已加入购物车", Toast.LENGTH_SHORT).show();
        });
        cart.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        orders.setOnClickListener(v -> startActivity(new Intent(this, OrderListActivity.class)));
        updateSummary();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateSummary();
    }

    private void updateSummary() {
        cartSummary.setText("购物车：" + OrderStore.cartCount() + "份，合计￥" + OrderStore.cartTotal());
    }

    private class DishAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return OrderStore.DISHES.length;
        }

        @Override
        public Object getItem(int position) {
            return OrderStore.DISHES[position];
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            OrderStore.Dish dish = OrderStore.DISHES[position];
            LinearLayout card = new LinearLayout(MainActivity.this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(Ui.dp(MainActivity.this, 10), Ui.dp(MainActivity.this, 10),
                    Ui.dp(MainActivity.this, 10), Ui.dp(MainActivity.this, 10));
            card.setBackground(Ui.rounded(Color.rgb(232, 245, 233)));
            card.setLayoutParams(new GridView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    Ui.dp(MainActivity.this, 150)));

            TextView name = Ui.text(MainActivity.this, dish.name, 18, Color.rgb(33, 33, 33));
            name.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
            TextView desc = Ui.text(MainActivity.this, dish.desc, 14, Color.rgb(90, 90, 90));
            TextView price = Ui.text(MainActivity.this, "￥" + dish.price, 18, Color.rgb(198, 40, 40));
            card.addView(name);
            card.addView(desc);
            card.addView(price);
            return card;
        }
    }
}
