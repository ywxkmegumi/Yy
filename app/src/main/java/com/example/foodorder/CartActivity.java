package com.example.foodorder;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CartActivity extends Activity {
    private ListView listView;
    private TextView totalView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout root = Ui.root(this, "购物车");

        listView = new ListView(this);
        root.addView(listView, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                Ui.dp(this, 360)));

        totalView = Ui.text(this, "", 18, Color.rgb(46, 125, 50));
        root.addView(totalView);

        LinearLayout row = Ui.row(this);
        android.widget.Button submit = Ui.button(this, "提交订单");
        android.widget.Button orders = Ui.button(this, "查看订单");
        Ui.addWeighted(row, submit);
        Ui.addWeighted(row, orders);
        root.addView(row);

        submit.setOnClickListener(v -> submitOrder());
        orders.setOnClickListener(v -> startActivity(new Intent(this, OrderListActivity.class)));
        loadCart();
    }

    private void loadCart() {
        List<String> rows = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : OrderStore.CART.entrySet()) {
            double price = OrderStore.priceOf(entry.getKey());
            int count = entry.getValue();
            rows.add(entry.getKey() + " ×" + count + "  ￥" + (price * count));
        }
        if (rows.isEmpty()) {
            rows.add("购物车为空");
        }
        listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, rows));
        totalView.setText("合计：￥" + OrderStore.cartTotal());
    }

    private void submitOrder() {
        if (OrderStore.CART.isEmpty()) {
            Toast.makeText(this, "请先选择菜品", Toast.LENGTH_SHORT).show();
            return;
        }
        OrderStore.submitOrder();
        Toast.makeText(this, "订单已提交", Toast.LENGTH_SHORT).show();
        loadCart();
    }
}
