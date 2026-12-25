package com.meituan.demo.server.impl;




import com.meituan.demo.bean.CashBox;
import com.meituan.demo.mapper.CashBoxMapper;
import com.meituan.demo.server.CashBoxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CashBoxServiceImpl implements CashBoxService{
    @Autowired
    private CashBoxMapper cashBoxMapper;

    @Override
    public boolean save(CashBox cashbox) {
        // 业务校验
        if (cashbox.getBoxNo() == null || cashbox.getBoxNo().trim().isEmpty()) {
            throw new RuntimeException("款箱编号不能为空");
        }
        // 插入，返回受影响行数 > 0 代表成功
        int rows = cashBoxMapper.insert(cashbox);
        return rows > 0;
    }

    @Override
    public CashBox getById(Long id) {
        // 业务校验
        if (id== null ) {
            throw new RuntimeException("款箱编号不能为空");
        }
        CashBox cashbox=cashBoxMapper.getById(id);
        return cashbox;
    }
}

