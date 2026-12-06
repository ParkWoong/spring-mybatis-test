package io.github.parkwoong.demo.infra.repository;

import io.github.parkwoong.demo.infra.mapper.ClientBackendApiMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class ClientBackendApiRepository {

    private final ClientBackendApiMapper mapper;

    public List<Map<String, String>> getClientBackendApis() {

        return mapper.selectAllClientBackendApi();
    }
}
